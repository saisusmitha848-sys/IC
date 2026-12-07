
const API = "http://localhost:3131/api/patients";

const $ = id => document.getElementById(id);

let patients = [];

async function api(url, method = "GET", data = null) {
    const options = {
        method,
        headers: { "Content-Type": "application/json" }
    };

    if (data) options.body = JSON.stringify(data);

    const response = await fetch(url, options);
    const result = await response.text();

    if (!response.ok) {
        throw new Error(result || "Request failed");
    }

    return result ? JSON.parse(result) : null;
}

function showMessage(message, type = "success") {
    $("message").textContent = message;
    $("message").className = "message " + type;

    setTimeout(() => {
        $("message").textContent = "";
    }, 4000);
}

function getFormData() {
    return {
        patientName: $("patientName").value.trim(),
        age: Number($("age").value),
        gender: $("gender").value,
        phoneNumber: $("phoneNumber").value.trim(),
        disease: $("disease").value.trim(),
        doctorName: $("doctorName").value.trim(),
        admissionDate: $("admissionDate").value || null,
        roomNumber: $("roomNumber").value.trim(),
        patientStatus: $("patientStatus").value
    };
}

function validate(data) {
    if (!data.patientName) {
        throw new Error("Patient name is required");
    }

    if (!Number.isInteger(data.age) || data.age <= 0) {
        throw new Error("Enter a valid patient age");
    }

    if (!data.patientStatus) {
        throw new Error("Please select patient status");
    }

    if (data.phoneNumber && !/^\d{10}$/.test(data.phoneNumber)) {
        throw new Error("Phone number must contain 10 digits");
    }
}

function safe(value) {
    return String(value ?? "").replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[char]);
}

// Dashboard statistics

function updateStats(data) {
    $("totalPatients").textContent = data.length;

    $("admittedPatients").textContent =
        data.filter(p => p.patientStatus === "ADMITTED").length;

    $("recoveredPatients").textContent =
        data.filter(p => p.patientStatus === "RECOVERED").length;

    $("otherPatients").textContent =
        data.filter(p => !["ADMITTED", "RECOVERED"].includes(p.patientStatus)).length;
}

// Display patients

function displayPatients(data) {
    patients = data;

    const tbody = $("patientData");
    tbody.innerHTML = "";

    if (!data.length) {
        tbody.innerHTML =
            '<tr><td colspan="8" class="empty">No patient records found</td></tr>';
    }

    data.forEach(p => {
        const row = document.createElement("tr");

        row.innerHTML = `
            <td>#${safe(p.id)}</td>
            <td><span class="patient-name">${safe(p.patientName)}</span></td>
            <td>${safe(p.age)} / ${safe(p.gender)}</td>
            <td>${safe(p.disease)}</td>
            <td>${safe(p.doctorName)}</td>
            <td>${safe(p.roomNumber)}</td>
            <td>
                <span class="status ${safe(p.patientStatus)}">
                    ${safe(p.patientStatus)}
                </span>
            </td>
            <td>
                <button class="action-btn edit-btn"
                    data-action="edit" data-id="${safe(p.id)}">Edit</button>
                <button class="action-btn delete-btn"
                    data-action="delete" data-id="${safe(p.id)}">Delete</button>
            </td>
        `;

        tbody.appendChild(row);
    });

    $("recordCount").textContent = data.length + " patient records";
    updateStats(data);
}

// Get all patients

async function getPatients() {
    try {
        const data = await api(API);
        displayPatients(data);
    } catch (error) {
        showMessage("Unable to load patients: " + error.message, "error");
        $("patientData").innerHTML =
            '<tr><td colspan="8" class="empty">Backend connection failed</td></tr>';
    }
}

// Add patient

$("patientFormElement").addEventListener("submit", async event => {
    event.preventDefault();

    try {
        const data = getFormData();
        validate(data);

        await api(API, "POST", data);

        showMessage("Patient added successfully!");
        resetForm();
        getPatients();

    } catch (error) {
        showMessage(error.message, "error");
    }
});

// Edit patient

async function editPatient(id) {
    try {
        const p = await api(`${API}/${id}`);

        $("patientId").value = p.id;
        $("patientName").value = p.patientName ?? "";
        $("age").value = p.age ?? "";
        $("gender").value = p.gender ?? "";
        $("phoneNumber").value = p.phoneNumber ?? "";
        $("disease").value = p.disease ?? "";
        $("doctorName").value = p.doctorName ?? "";
        $("admissionDate").value = p.admissionDate ?? "";
        $("roomNumber").value = p.roomNumber ?? "";
        $("patientStatus").value = p.patientStatus ?? "";

        $("formTitle").textContent = "Update Patient Details";
        $("saveBtn").classList.add("hidden");
        $("updateBtn").classList.remove("hidden");

        $("patientForm").scrollIntoView({ behavior: "smooth" });

    } catch (error) {
        showMessage(error.message, "error");
    }
}

// Update patient

$("updateBtn").addEventListener("click", async () => {
    try {
        const id = $("patientId").value;
        const data = getFormData();

        validate(data);

        await api(`${API}/${id}`, "PUT", data);

        showMessage("Patient updated successfully!");
        resetForm();
        getPatients();

    } catch (error) {
        showMessage(error.message, "error");
    }
});

// Delete patient

async function deletePatient(id) {
    if (!confirm("Are you sure you want to delete this patient?")) return;

    try {
        await api(`${API}/${id}`, "DELETE");

        showMessage("Patient deleted successfully!");
        getPatients();

    } catch (error) {
        showMessage(error.message, "error");
    }
}

// Table button actions

$("patientData").addEventListener("click", event => {
    const button = event.target.closest("button[data-action]");
    if (!button) return;

    const id = button.dataset.id;

    if (button.dataset.action === "edit") {
        editPatient(id);
    } else if (button.dataset.action === "delete") {
        deletePatient(id);
    }
});

// Search patients

$("searchBtn").addEventListener("click", async () => {
    try {
        const doctor = $("searchDoctor").value.trim();
        const disease = $("searchDisease").value.trim();
        const status = $("searchStatus").value;
        const age = $("searchAge").value.trim();

        const filters = [];

        if (doctor) {
            filters.push(api(`${API}/doctor/${encodeURIComponent(doctor)}`));
        }

        if (disease) {
            filters.push(api(`${API}/disease/${encodeURIComponent(disease)}`));
        }

        if (status) {
            filters.push(api(`${API}/status/${encodeURIComponent(status)}`));
        }

        if (age !== "") {
            const number = Number(age);

            if (!Number.isInteger(number) || number < 0) {
                throw new Error("Enter a valid age");
            }

            filters.push(api(`${API}/age/above/${number}`));
        }

        if (!filters.length) {
            await getPatients();
            return;
        }

        const results = await Promise.all(filters);

        let filtered = results[0];

        results.slice(1).forEach(list => {
            const ids = new Set(list.map(p => p.id));
            filtered = filtered.filter(p => ids.has(p.id));
        });

        displayPatients(filtered);

        showMessage("Search completed successfully!");

    } catch (error) {
        showMessage(error.message, "error");
    }
});

// Clear search

$("clearSearchBtn").addEventListener("click", () => {
    $("searchDoctor").value = "";
    $("searchDisease").value = "";
    $("searchStatus").value = "";
    $("searchAge").value = "";

    getPatients();
});

// Reset form

function resetForm() {
    $("patientFormElement").reset();
    $("patientId").value = "";

    $("formTitle").textContent = "Register New Patient";
    $("saveBtn").classList.remove("hidden");
    $("updateBtn").classList.add("hidden");
}

$("resetBtn").addEventListener("click", resetForm);

$("refreshBtn").addEventListener("click", getPatients);

// Initial loading

getPatients();
