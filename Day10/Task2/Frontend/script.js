
const API = "http://localhost:3020/api/employees";

let employees = [];

// LOAD EMPLOYEES FROM SPRING BOOT

async function loadEmployees() {
    const table = document.getElementById("employeeTable");

    table.innerHTML = `<tr><td colspan="7" class="empty">Loading employees...</td></tr>`;

    try {
        const response = await fetch(API);

        if (!response.ok) {
            throw new Error("Unable to load employees");
        }

        employees = await response.json();

        displayEmployees();
        updateDashboard();

    } catch (error) {
        table.innerHTML = `<tr><td colspan="7" class="empty">
            Backend connection failed. Start your Spring Boot application.
        </td></tr>`;

        showToast("Unable to connect to Spring Boot!");
        console.error(error);
    }
}

// DISPLAY EMPLOYEES

function displayEmployees() {

    const table = document.getElementById("employeeTable");

    const search = document.getElementById("searchInput").value.toLowerCase();

    const status = document.getElementById("statusFilter").value;

    const filtered = employees.filter(emp => {

        const name = (emp.employeeName || "").toLowerCase();
        const email = (emp.email || "").toLowerCase();
        const department = (emp.department || "").toLowerCase();

        const matchesSearch =
            name.includes(search) ||
            email.includes(search) ||
            department.includes(search);

        const matchesStatus =
            status === "ALL" || emp.employmentStatus === status;

        return matchesSearch && matchesStatus;
    });

    if (filtered.length === 0) {
        table.innerHTML = `<tr><td colspan="7" class="empty">
            No employees found.
        </td></tr>`;
    } else {

        table.innerHTML = filtered.map(emp => `

            <tr>
                <td>
                    ${escapeHTML(emp.employeeName)}
                    <br>
                    <small>${escapeHTML(emp.email)}</small>
                </td>

                <td>${escapeHTML(emp.designation)}</td>

                <td>${escapeHTML(emp.department)}</td>

                <td>₹${Number(emp.salary).toLocaleString("en-IN")}</td>

                <td>${escapeHTML(emp.joiningDate)}</td>

                <td>
                    <span class="status ${emp.employmentStatus}">
                        ${escapeHTML(emp.employmentStatus)}
                    </span>
                </td>

                <td>
                    <button class="action-btn edit-btn"
                        onclick="editEmployee(${Number(emp.id)})">
                        Edit
                    </button>

                    <button class="action-btn delete-btn"
                        onclick="deleteEmployee(${Number(emp.id)})">
                        Delete
                    </button>
                </td>
            </tr>

        `).join("");
    }

    document.getElementById("employeeCount").innerText =
        `Showing ${filtered.length} of ${employees.length} employees`;
}

// PREVENT HTML INJECTION

function escapeHTML(value) {
    return String(value ?? "").replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[char]);
}

// UPDATE DASHBOARD CARDS

function updateDashboard() {

    document.getElementById("totalEmployees").innerText =
        employees.length;

    document.getElementById("activeEmployees").innerText =
        employees.filter(e => e.employmentStatus === "ACTIVE").length;

    const departments = new Set(
        employees.map(e => e.department).filter(Boolean)
    );

    document.getElementById("totalDepartments").innerText =
        departments.size;

    const salary = employees.reduce(
        (total, emp) => total + Number(emp.salary || 0), 0
    );

    document.getElementById("totalSalary").innerText =
        "₹" + salary.toLocaleString("en-IN");
}

// OPEN ADD EMPLOYEE FORM

function openForm() {

    document.getElementById("employeeForm").reset();

    document.getElementById("employeeId").value = "";

    document.getElementById("formTitle").innerText =
        "Add New Employee";

    document.getElementById("saveBtn").innerText =
        "Save Employee";

    document.getElementById("employeeModal").style.display = "flex";
}

// CLOSE FORM

function closeForm() {
    document.getElementById("employeeModal").style.display = "none";
}

// ADD OR UPDATE EMPLOYEE

document.getElementById("employeeForm").addEventListener("submit",
    async function(event) {

        event.preventDefault();

        const id = document.getElementById("employeeId").value;

        const employee = {

            employeeName: document.getElementById("employeeName").value.trim(),

            email: document.getElementById("email").value.trim(),

            phoneNumber: document.getElementById("phoneNumber").value.trim(),

            designation: document.getElementById("designation").value.trim(),

            department: document.getElementById("department").value.trim(),

            salary: Number(document.getElementById("salary").value),

            joiningDate: document.getElementById("joiningDate").value,

            employmentStatus: document.getElementById("employmentStatus").value
        };

        const button = document.getElementById("saveBtn");

        button.disabled = true;
        button.innerText = "Saving...";

        try {

            const response = await fetch(
                id ? `${API}/${id}` : API,
                {
                    method: id ? "PUT" : "POST",

                    headers: {
                        "Content-Type": "application/json"
                    },

                    body: JSON.stringify(employee)
                }
            );

            if (!response.ok) {
                throw new Error("Save operation failed");
            }

            closeForm();

            showToast(id
                ? "Employee updated successfully!"
                : "Employee added successfully!");

            await loadEmployees();

        } catch (error) {

            showToast("Error saving employee. Check backend API.");
            console.error(error);

        } finally {

            button.disabled = false;
            button.innerText = id ? "Update Employee" : "Save Employee";
        }
    }
);

// EDIT EMPLOYEE

function editEmployee(id) {

    const emp = employees.find(e => e.id === id);

    if (!emp) {
        showToast("Employee not found!");
        return;
    }

    document.getElementById("employeeId").value = emp.id;

    document.getElementById("employeeName").value = emp.employeeName || "";

    document.getElementById("email").value = emp.email || "";

    document.getElementById("phoneNumber").value = emp.phoneNumber || "";

    document.getElementById("designation").value = emp.designation || "";

    document.getElementById("department").value = emp.department || "";

    document.getElementById("salary").value = emp.salary || 0;

    document.getElementById("joiningDate").value =
        emp.joiningDate ? String(emp.joiningDate).substring(0, 10) : "";

    document.getElementById("employmentStatus").value =
        emp.employmentStatus || "ACTIVE";

    document.getElementById("formTitle").innerText =
        "Update Employee";

    document.getElementById("saveBtn").innerText =
        "Update Employee";

    document.getElementById("employeeModal").style.display = "flex";
}

// DELETE EMPLOYEE

async function deleteEmployee(id) {

    const confirmDelete = confirm(
        "Are you sure you want to delete this employee?"
    );

    if (!confirmDelete) return;

    try {

        const response = await fetch(`${API}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Delete operation failed");
        }

        showToast("Employee deleted successfully!");

        await loadEmployees();

    } catch (error) {

        showToast("Unable to delete employee!");
        console.error(error);
    }
}

// TOAST MESSAGE

function showToast(message) {

    const toast = document.getElementById("toast");

    toast.innerText = message;
    toast.style.display = "block";

    setTimeout(() => {
        toast.style.display = "none";
    }, 3000);
}

// INITIAL LOAD

loadEmployees();
