
const API_URL = "http://localhost:1212/api/students";

let students = [];



async function loadStudents() {

    const table = document.getElementById("studentTable");
    const message = document.getElementById("message");

    table.innerHTML = `
        <tr><td colspan="6" class="empty">Loading students...</td></tr>`;

    message.innerText = "";

    try {

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch student records");
        }

        students = await response.json();

        displayStudents(students);
        updateStatistics();
        loadDepartments();

    } catch (error) {

        table.innerHTML = `
            <tr>
                <td colspan="6" class="empty">
                    ⚠️ Unable to connect to Spring Boot API
                </td>
            </tr>`;

        message.innerText = error.message;
    }
}




function displayStudents(data) {

    const table = document.getElementById("studentTable");

    table.innerHTML = "";

    if (data.length === 0) {

        table.innerHTML = `
            <tr>
                <td colspan="6" class="empty">
                    No student records found!
                </td>
            </tr>`;

    }

    data.forEach(student => {

        const row = document.createElement("tr");

      

        const nameCell = document.createElement("td");

        const info = document.createElement("div");
        info.className = "student-info";

        const avatar = document.createElement("div");
        avatar.className = "student-avatar";
        avatar.innerText = (student.studentName || "S")
            .charAt(0).toUpperCase();

        const name = document.createElement("span");
        name.innerText = student.studentName || "-";

        info.append(avatar, name);
        nameCell.appendChild(info);

        row.appendChild(nameCell);

      

        [
            student.id,
            student.department,
            student.year
        ].forEach(value => {

            const cell = document.createElement("td");
            cell.innerText = value ?? "-";
            row.appendChild(cell);

        });

       

        const feeCell = document.createElement("td");

        const badge = document.createElement("span");

        const isPaid =
            String(student.feeStatus).toLowerCase() === "paid";

        badge.className = "badge " +
            (isPaid ? "paid" : "pending");

        badge.innerText = student.feeStatus || "Unknown";

        feeCell.appendChild(badge);
        row.appendChild(feeCell);

        

        const actionCell = document.createElement("td");

        const viewButton = document.createElement("button");

        viewButton.className = "action-btn";
        viewButton.innerText = "View Details";

        viewButton.onclick = () => viewStudent(student.id);

        actionCell.appendChild(viewButton);
        row.appendChild(actionCell);

        table.appendChild(row);

    });

    document.getElementById("recordCount").innerText =
        "Showing " + data.length + " students";

}




function updateStatistics() {

    const total = students.length;

    const paid = students.filter(s =>
        String(s.feeStatus).toLowerCase() === "paid"
    ).length;

    const pending = students.filter(s =>
        String(s.feeStatus).toLowerCase() === "pending"
    ).length;

    const departments = new Set(
        students.map(s => s.department).filter(Boolean)
    ).size;

    document.getElementById("total").innerText = total;

    document.getElementById("paid").innerText = paid;

    document.getElementById("pending").innerText = pending;

    document.getElementById("departments").innerText = departments;

    document.getElementById("feePaid").innerText = paid;

    document.getElementById("feePending").innerText = pending;

}




function loadDepartments() {

    const filter = document.getElementById("departmentFilter");

    const departments = [...new Set(
        students.map(s => s.department).filter(Boolean)
    )];

    filter.innerHTML = '<option value="">All Departments</option>';

    departments.forEach(dept => {

        const option = document.createElement("option");

        option.value = dept;
        option.innerText = dept;

        filter.appendChild(option);

    });

  

    const cards = document.getElementById("departmentCards");

    cards.innerHTML = "";

    departments.forEach(dept => {

        const count = students.filter(
            s => s.department === dept
        ).length;

        const card = document.createElement("div");

        card.className = "department-item";

        const title = document.createElement("h3");
        title.innerText = dept;

        const text = document.createElement("p");
        text.innerText = count + " Students";

        card.append(title, text);
        cards.appendChild(card);

    });

}




function searchStudents() {

    const search = document.getElementById("search")
        .value.toLowerCase();

    const department = document.getElementById("departmentFilter")
        .value;

    const fee = document.getElementById("feeFilter")
        .value.toLowerCase();

    const filtered = students.filter(student => {

        const matchSearch =
            String(student.id).toLowerCase().includes(search) ||
            String(student.studentName).toLowerCase().includes(search) ||
            String(student.department).toLowerCase().includes(search);

        const matchDepartment =
            !department || student.department === department;

        const matchFee =
            !fee ||
            String(student.feeStatus).toLowerCase() === fee;

        return matchSearch && matchDepartment && matchFee;

    });

    displayStudents(filtered);

}




function viewStudent(id) {

    const student = students.find(s => s.id === id);

    if (!student) return;

    document.getElementById("modalName").innerText =
        student.studentName || "Student";

    document.getElementById("modalAvatar").innerText =
        (student.studentName || "S").charAt(0).toUpperCase();

    const details = document.getElementById("studentDetails");

    details.innerHTML = "";

    const fields = {
        "Student ID": student.id,
        "Department": student.department,
        "Academic Year": student.year,
        "Email": student.email,
        "Phone Number": student.phoneNumber,
        "Fee Status": student.feeStatus,
        "Admission Date": student.admissionDate
    };

    Object.entries(fields).forEach(([key, value]) => {

        const row = document.createElement("div");
        row.className = "detail-row";

        const label = document.createElement("span");
        label.innerText = key;

        const content = document.createElement("span");
        content.innerText = value ?? "-";

        row.append(label, content);
        details.appendChild(row);

    });

    document.getElementById("studentModal").style.display = "flex";

}




function closeModal() {

    document.getElementById("studentModal").style.display = "none";

}

document.getElementById("studentModal").addEventListener("click", e => {

    if (e.target.id === "studentModal") {
        closeModal();
    }

});




function showSection(section, element) {

    document.querySelectorAll(".nav-link").forEach(link => {
        link.classList.remove("active");
    });

    element.classList.add("active");

    const sections = {
        dashboard: "Dashboard Overview",
        students: "Student Management",
        departments: "Department Overview",
        fees: "Fee Management",
        reports: "Student Reports"
    };

    document.getElementById("pageTitle").innerText =
        sections[section];

    const showDashboard = section === "dashboard";

    document.querySelector(".welcome-banner").style.display =
        showDashboard ? "flex" : "none";

    document.querySelector(".stats-grid").style.display =
        showDashboard ? "grid" : "none";

    document.getElementById("students").style.display =
        section === "dashboard" || section === "students"
            ? "block" : "none";

    document.getElementById("departmentsSection").style.display =
        section === "dashboard" || section === "departments"
            ? "block" : "none";

    document.getElementById("feesSection").style.display =
        section === "dashboard" || section === "fees"
            ? "block" : "none";

    document.getElementById("reportsSection").style.display =
        section === "dashboard" || section === "reports"
            ? "block" : "none";

    if (section === "students") {
        loadStudents();
    }

}




function exportCSV() {

    if (students.length === 0) {
        alert("Please load student records first!");
        return;
    }

    const headers = [
        "ID",
        "Student Name",
        "Department",
        "Year",
        "Email",
        "Phone Number",
        "Fee Status",
        "Admission Date"
    ];

    const rows = students.map(s => [
        s.id,
        s.studentName,
        s.department,
        s.year,
        s.email,
        s.phoneNumber,
        s.feeStatus,
        s.admissionDate
    ]);

    const csv = [headers, ...rows]
        .map(row => row.map(value =>
            '"' + String(value ?? "").replace(/"/g, '""') + '"'
        ).join(","))
        .join("\n");

    const blob = new Blob(
        ["\uFEFF" + csv],
        { type: "text/csv;charset=utf-8;" }
    );

    const link = document.createElement("a");

    link.href = URL.createObjectURL(blob);
    link.download = "Student_Report.csv";

    link.click();

    URL.revokeObjectURL(link.href);

}




loadStudents();
