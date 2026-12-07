
const API = "http://localhost:2222/api/enrollments";

const $ = id => document.getElementById(id);

let allRecords = [];

async function api(url, method = "GET", data = null) {
    const options = {
        method,
        headers: { "Content-Type": "application/json" }
    };

    if (data !== null) {
        options.body = JSON.stringify(data);
    }

    let response;

    try {
        response = await fetch(url, options);
    } catch (error) {
        throw new Error(
            "Cannot connect to backend. Check Spring Boot port 2222 and server status."
        );
    }

    const text = await response.text();

    if (!response.ok) {
        throw new Error(text || `Request failed: ${response.status}`);
    }

    if (!text) return null;

    try {
        return JSON.parse(text);
    } catch {
        return text;
    }
}

function showMessage(message, type = "success") {
    const box = $("message");
    box.textContent = message;
    box.className = "message " + type;

    setTimeout(() => {
        box.className = "message";
    }, 4500);
}

function money(value) {
    return "₹" + Number(value || 0).toLocaleString("en-IN", {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    });
}

function escapeHTML(value) {
    return String(value ?? "").replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[char]);
}

function updatePaymentPreview() {
    const fee = Number($("courseFee").value || 0);
    const paid = Number($("amountPaid").value || 0);
    $("remainingFee").textContent = money(fee - paid);
}

$("courseFee").addEventListener("input", updatePaymentPreview);
$("amountPaid").addEventListener("input", updatePaymentPreview);

function getFormData() {
    const feeText = $("courseFee").value.trim();
    const paidText = $("amountPaid").value.trim();

    if (!feeText || !paidText) {
        throw new Error("Please enter course fee and amount paid.");
    }

    const courseFee = Number(feeText);
    const amountPaid = Number(paidText);

    if (!Number.isFinite(courseFee) || !Number.isFinite(amountPaid) ||
        courseFee < 0 || amountPaid < 0) {
        throw new Error("Enter valid payment amounts.");
    }

    if (amountPaid > courseFee) {
        throw new Error("Amount paid cannot exceed course fee.");
    }

    if (!$("studentName").value.trim() ||
        !$("email").value.trim() ||
        !$("courseName").value) {
        throw new Error("Please fill all required fields.");
    }

    return {
        studentName: $("studentName").value.trim(),
        email: $("email").value.trim(),
        courseName: $("courseName").value,
        trainerName: $("trainerName").value.trim(),
        courseFee: courseFee,
        amountPaid: amountPaid,
        enrollmentDate: $("enrollmentDate").value || null,
        enrollmentStatus: $("enrollmentStatus").value
    };
}

// POST - Add enrollment
$("enrollmentFormElement").addEventListener("submit", async function(e) {
    e.preventDefault();

    try {
        const data = getFormData();

        const id = $("enrollmentId").value;

        if (id) {
            await api(`${API}/${id}`, "PUT", data);
            showMessage("Enrollment updated successfully!");
        } else {
            await api(API, "POST", data);
            showMessage("New enrollment added successfully!");
        }

        resetForm();
        await loadAll();

    } catch (error) {
        showMessage(error.message, "error");
    }
});

// GET - Load all enrollments
async function loadAll() {
    try {
        const records = await api(API);
        allRecords = Array.isArray(records) ? records : [];

        renderRecords(allRecords);
        updateDashboard(allRecords);

    } catch (error) {
        showMessage(error.message, "error");
        $("enrollmentData").innerHTML =
            `<tr><td colspan="9" class="empty">${escapeHTML(error.message)}</td></tr>`;
    }
}

// Display records
function renderRecords(records) {
    $("recordCount").textContent =
        `Showing ${records.length} records`;

    if (!records.length) {
        $("enrollmentData").innerHTML =
            `<tr><td colspan="9" class="empty">No enrollment records found.</td></tr>`;
        return;
    }

    $("enrollmentData").innerHTML = records.map(item => {
        const pending = Number(item.courseFee || 0) -
                        Number(item.amountPaid || 0);

        const status = String(item.enrollmentStatus || "ACTIVE").toUpperCase();

        return `
        <tr>
            <td>#${item.id}</td>
            <td>
                <div class="student-name">${escapeHTML(item.studentName)}</div>
                <div class="student-email">${escapeHTML(item.email)}</div>
            </td>
            <td>${escapeHTML(item.courseName)}</td>
            <td>${escapeHTML(item.trainerName || "-")}</td>
            <td>${money(item.courseFee)}</td>
            <td>${money(item.amountPaid)}</td>
            <td>${money(pending)}</td>
            <td><span class="status ${status}">${escapeHTML(status)}</span></td>
            <td>
                <button class="action-btn edit-btn"
                    onclick="editEnrollment(${item.id})">Edit</button>
                <button class="action-btn delete-btn"
                    onclick="deleteEnrollment(${item.id})">Delete</button>
            </td>
        </tr>`;
    }).join("");
}

// Dashboard statistics
function updateDashboard(records) {
    const active = records.filter(x =>
        String(x.enrollmentStatus).toUpperCase() === "ACTIVE");

    const completed = records.filter(x =>
        String(x.enrollmentStatus).toUpperCase() === "COMPLETED");

    const pending = records.filter(x =>
        Number(x.amountPaid || 0) < Number(x.courseFee || 0));

    const totalPending = pending.reduce((sum, x) =>
        sum + Number(x.courseFee || 0) - Number(x.amountPaid || 0), 0);

    $("totalCount").textContent = records.length;
    $("activeCount").textContent = active.length;
    $("completedCount").textContent = completed.length;
    $("pendingAmount").textContent = money(totalPending);
    $("pendingCount").textContent =
        pending.length + " unpaid enrollments";
}

// GET - By ID, then fill form for PUT
async function editEnrollment(id) {
    try {
        const item = await api(`${API}/${id}`);

        $("enrollmentId").value = item.id;
        $("studentName").value = item.studentName || "";
        $("email").value = item.email || "";
        $("courseName").value = item.courseName || "";
        $("trainerName").value = item.trainerName || "";
        $("courseFee").value = item.courseFee ?? "";
        $("amountPaid").value = item.amountPaid ?? 0;
        $("enrollmentDate").value = item.enrollmentDate || "";
        $("enrollmentStatus").value = item.enrollmentStatus || "ACTIVE";

        $("formTitle").textContent = "Update Enrollment";
        $("saveBtn").classList.add("hidden");
        $("updateBtn").classList.remove("hidden");

        updatePaymentPreview();

        $("enrollmentForm").scrollIntoView({ behavior: "smooth" });

    } catch (error) {
        showMessage(error.message, "error");
    }
}

// PUT - Update enrollment
$("updateBtn").addEventListener("click", async function() {
    try {
        const id = $("enrollmentId").value;

        if (!id) {
            throw new Error("Select an enrollment to update.");
        }

        const data = getFormData();

        await api(`${API}/${id}`, "PUT", data);

        showMessage("Enrollment updated successfully!");
        resetForm();
        await loadAll();

    } catch (error) {
        showMessage(error.message, "error");
    }
});

// DELETE - Remove enrollment
async function deleteEnrollment(id) {
    if (!confirm("Are you sure you want to delete enrollment #" + id + "?")) {
        return;
    }

    try {
        await api(`${API}/${id}`, "DELETE");
        showMessage("Enrollment deleted successfully!");
        await loadAll();

    } catch (error) {
        showMessage(error.message, "error");
    }
}

// Search records using backend endpoints
async function searchRecords() {
    try {
        const id = $("searchId").value.trim();
        const course = $("searchCourse").value.trim();
        const email = $("searchEmail").value.trim();
        const status = $("searchStatus").value;

        let results;

        if (id) {
            results = [await api(`${API}/${encodeURIComponent(id)}`)];
        } else if (course) {
            results = await api(`${API}/course/${encodeURIComponent(course)}`);
        } else if (email) {
            results = await api(`${API}/student/${encodeURIComponent(email)}`);
        } else if (status) {
            results = await api(`${API}/status/${encodeURIComponent(status)}`);
        } else {
            results = await api(API);
        }

        renderRecords(Array.isArray(results) ? results : [results]);

    } catch (error) {
        $("enrollmentData").innerHTML =
            `<tr><td colspan="9" class="empty">${escapeHTML(error.message)}</td></tr>`;
        $("recordCount").textContent = "Search result";
    }
}

// Search by status
async function filterStatus(status) {
    try {
        const records = await api(`${API}/status/${encodeURIComponent(status)}`);
        renderRecords(records);
        $("records").scrollIntoView({ behavior: "smooth" });
    } catch (error) {
        showMessage(error.message, "error");
    }
}

// GET - Pending fees
async function loadPending() {
    try {
        const records = await api(`${API}/pending-fees`);
        renderRecords(records);
        $("records").scrollIntoView({ behavior: "smooth" });
    } catch (error) {
        showMessage(error.message, "error");
    }
}

// Clear search
function clearSearch() {
    $("searchId").value = "";
    $("searchCourse").value = "";
    $("searchEmail").value = "";
    $("searchStatus").value = "";
    loadAll();
}

// Reset form
function resetForm() {
    $("enrollmentFormElement").reset();
    $("enrollmentId").value = "";
    $("formTitle").textContent = "Create Enrollment";
    $("saveBtn").classList.remove("hidden");
    $("updateBtn").classList.add("hidden");
    $("amountPaid").value = "0";
    $("remainingFee").textContent = "₹0.00";
}

function newEnrollment() {
    resetForm();
    $("enrollmentForm").scrollIntoView({ behavior: "smooth" });
}

$("pendingLink").addEventListener("click", loadPending);

// Initial load
loadAll();
