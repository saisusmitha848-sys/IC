
const API_URL = "http://localhost:3010/api/vehicle-services";

let allServices = [];

// Load existing services from backend
async function loadServices() {

    const table = document.getElementById("serviceTable");
    const message = document.getElementById("message");

    table.innerHTML = `
        <tr>
            <td colspan="9">Loading records...</td>
        </tr>
    `;

    message.textContent = "";

    try {

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch vehicle services");
        }

        const data = await response.json();

        if (!Array.isArray(data)) {
            throw new Error("Invalid API response format");
        }

        allServices = data;

        displayServices(allServices);
        updateStatistics(allServices);

        message.textContent = "Data loaded successfully!";
        message.className = "success";

    } catch (error) {

        table.innerHTML = `
            <tr>
                <td colspan="9">No records available or server connection failed.</td>
            </tr>
        `;

        message.textContent =
            "Error: " + error.message +
            ". Check whether your Spring Boot server is running.";

        message.className = "error";

        updateStatistics([]);
        console.error(error);
    }
}

// Display records in HTML table
function displayServices(services) {

    const table = document.getElementById("serviceTable");

    table.innerHTML = "";

    if (services.length === 0) {

        table.innerHTML = `
            <tr>
                <td colspan="9">No vehicle service records found.</td>
            </tr>
        `;

        document.getElementById("recordCount").textContent =
            "Showing 0 records";

        return;
    }

    services.forEach(service => {

        const status = (service.serviceStatus || "").toUpperCase();

        let statusClass = "";

        if (status === "PENDING") {
            statusClass = "pending";
        } else if (status === "IN_PROGRESS") {
            statusClass = "in-progress";
        } else if (status === "COMPLETED") {
            statusClass = "completed";
        }

        const row = document.createElement("tr");

        const values = [
            service.id,
            service.customerName,
            service.phoneNumber,
            service.vehicleNumber,
            service.vehicleModel,
            service.serviceType
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "-";
            row.appendChild(cell);
        });

        const chargeCell = document.createElement("td");
        chargeCell.textContent =
            service.serviceCharge == null
                ? "-"
                : Number(service.serviceCharge).toLocaleString("en-IN");

        row.appendChild(chargeCell);

        const dateCell = document.createElement("td");
        dateCell.textContent = service.serviceDate ?? "-";
        row.appendChild(dateCell);

        const statusCell = document.createElement("td");

        const badge = document.createElement("span");
        badge.className = "status " + statusClass;
        badge.textContent = status || "-";

        statusCell.appendChild(badge);
        row.appendChild(statusCell);

        table.appendChild(row);
    });

    document.getElementById("recordCount").textContent =
        `Showing ${services.length} records`;
}

// Update dashboard statistics
function updateStatistics(services) {

    document.getElementById("totalCount").textContent =
        services.length;

    document.getElementById("pendingCount").textContent =
        services.filter(s =>
            (s.serviceStatus || "").toUpperCase() === "PENDING"
        ).length;

    document.getElementById("progressCount").textContent =
        services.filter(s =>
            (s.serviceStatus || "").toUpperCase() === "IN_PROGRESS"
        ).length;

    document.getElementById("completedCount").textContent =
        services.filter(s =>
            (s.serviceStatus || "").toUpperCase() === "COMPLETED"
        ).length;
}

// Search by customer name or vehicle number
document.getElementById("searchInput").addEventListener(
    "input",
    function () {

        const searchValue = this.value.toLowerCase().trim();

        const filteredServices = allServices.filter(service => {

            const customer = (service.customerName || "").toLowerCase();
            const vehicle = (service.vehicleNumber || "").toLowerCase();

            return customer.includes(searchValue) ||
                   vehicle.includes(searchValue);
        });

        displayServices(filteredServices);
    }
);

// Automatically load data when page opens
document.addEventListener("DOMContentLoaded", loadServices);