
const API = "http://localhost:4141/api/vehicle-services";

let services = [];

const $ = id => document.getElementById(id);

// API CONNECTION
async function api(url, method = "GET", data = null) {

    const options = {
        method: method,
        headers: {
            "Content-Type": "application/json",
            "Accept": "application/json"
        }
    };

    if (data !== null) {
        options.body = JSON.stringify(data);
    }

    let response;

    try {
        response = await fetch(url, options);
    } catch (error) {
        throw new Error(
            "Backend connection failed! Start Spring Boot on port 4141."
        );
    }

    const result = await response.text();

    if (!response.ok) {
        let message = result;

        try {
            const json = JSON.parse(result);
            message = json.message || json.error || result;
        } catch (e) {}

        throw new Error(message || `HTTP Error ${response.status}`);
    }

    if (!result) return null;

    try {
        return JSON.parse(result);
    } catch (e) {
        return result;
    }
}

// NOTIFICATION
function notify(message, type = "success") {

    const box = $("message");

    box.textContent = message;
    box.className = "message " + type;

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}

// FORM DATA
function getFormData() {

    return {
        customerName: $("customerName").value.trim(),
        phoneNumber: $("phoneNumber").value.trim(),
        vehicleNumber: $("vehicleNumber").value.trim().toUpperCase(),
        vehicleModel: $("vehicleModel").value.trim(),
        serviceType: $("serviceType").value,
        serviceCharge: Number($("serviceCharge").value),
        serviceDate: $("serviceDate").value || null,
        serviceStatus: $("serviceStatus").value
    };
}

// VALIDATION
function validate(data) {

    if (!data.customerName || !data.vehicleNumber) {
        throw new Error("Customer name and vehicle number are required.");
    }

    if (!data.serviceCharge && data.serviceCharge !== 0 ||
        data.serviceCharge < 0 || !Number.isFinite(data.serviceCharge)) {
        throw new Error("Enter a valid service charge.");
    }

    if (data.phoneNumber &&
        !/^[0-9]{10}$/.test(data.phoneNumber)) {
        throw new Error("Enter a valid 10-digit phone number.");
    }

    if (!["PENDING", "IN_PROGRESS", "COMPLETED"].includes(data.serviceStatus)) {
        throw new Error("Select a valid service status.");
    }
}

// POST - ADD SERVICE
$("serviceFormElement").addEventListener("submit", async function(e) {

    e.preventDefault();

    const button = $("saveBtn");

    button.disabled = true;
    button.textContent = "Saving...";

    try {

        const data = getFormData();

        validate(data);

        const result = await api(API, "POST", data);

        notify(
            "Vehicle service added successfully! Service ID: " + result.id
        );

        resetForm();
        await getServices();

    } catch (error) {

        notify(error.message, "error");

    } finally {

        button.disabled = false;
        button.textContent = "+ Add Service";
    }
});

// GET - ALL SERVICES
async function getServices() {

    try {

        services = await api(API);

        displayServices(services);
        updateStats(services);

    } catch (error) {

        notify(error.message, "error");

        $("serviceData").innerHTML =
            `<tr><td colspan="10">${escapeHTML(error.message)}</td></tr>`;
    }
}

// DISPLAY SERVICES
function displayServices(data) {

    $("recordCount").textContent =
        data.length + (data.length === 1 ? " record" : " records");

    if (!data || data.length === 0) {

        $("serviceData").innerHTML =
            `<tr><td colspan="10">No service records found.</td></tr>`;

        return;
    }

    $("serviceData").innerHTML = data.map(s => {

        const status = (s.serviceStatus || "PENDING").toUpperCase();

        return `
        <tr>
            <td>#${s.id}</td>
            <td>${escapeHTML(s.customerName)}</td>
            <td>${escapeHTML(s.phoneNumber || "-")}</td>
            <td><strong>${escapeHTML(s.vehicleNumber)}</strong></td>
            <td>${escapeHTML(s.vehicleModel || "-")}</td>
            <td>${escapeHTML(s.serviceType || "-")}</td>
            <td>₹${Number(s.serviceCharge || 0).toFixed(2)}</td>
            <td>${escapeHTML(s.serviceDate || "-")}</td>

            <td>
                <span class="status ${status}">
                    ${escapeHTML(status.replace("_", " "))}
                </span>
            </td>

            <td>
                <button class="action-btn edit"
                    onclick="editService(${s.id})">Edit</button>

                <button class="action-btn delete"
                    onclick="deleteService(${s.id})">Delete</button>
            </td>
        </tr>`;

    }).join("");
}

// SAFE HTML
function escapeHTML(value) {

    return String(value ?? "").replace(/[&<>"']/g, c => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[c]);
}

// DASHBOARD STATISTICS
function updateStats(data) {

    $("total").textContent = data.length;

    $("pending").textContent = data.filter(
        s => s.serviceStatus?.toUpperCase() === "PENDING"
    ).length;

    $("progress").textContent = data.filter(
        s => s.serviceStatus?.toUpperCase() === "IN_PROGRESS"
    ).length;

    $("completed").textContent = data.filter(
        s => s.serviceStatus?.toUpperCase() === "COMPLETED"
    ).length;
}

// GET BY ID - EDIT SERVICE
async function editService(id) {

    try {

        const s = await api(`${API}/${id}`);

        $("serviceId").value = s.id;
        $("customerName").value = s.customerName || "";
        $("phoneNumber").value = s.phoneNumber || "";
        $("vehicleNumber").value = s.vehicleNumber || "";
        $("vehicleModel").value = s.vehicleModel || "";
        $("serviceType").value = s.serviceType || "";
        $("serviceCharge").value = s.serviceCharge ?? "";
        $("serviceDate").value = s.serviceDate || "";
        $("serviceStatus").value = s.serviceStatus || "PENDING";

        $("saveBtn").hidden = true;
        $("updateBtn").hidden = false;

        $("formMode").textContent = "EDIT SERVICE";

        $("serviceForm").scrollIntoView({
            behavior: "smooth"
        });

        notify("Service details loaded. You can now edit.");

    } catch (error) {

        notify(error.message, "error");
    }
}

// PUT - UPDATE SERVICE
async function updateService() {

    const id = $("serviceId").value;

    if (!id) {
        notify("Please select a service first.", "error");
        return;
    }

    try {

        const data = getFormData();

        validate(data);

        await api(`${API}/${id}`, "PUT", data);

        notify("Vehicle service updated successfully!");

        resetForm();
        await getServices();

    } catch (error) {

        notify(error.message, "error");
    }
}

// DELETE SERVICE
async function deleteService(id) {

    if (!confirm("Are you sure you want to delete service #" + id + "?")) {
        return;
    }

    try {

        const result = await api(`${API}/${id}`, "DELETE");

        notify(result || "Service deleted successfully!");

        if ($("serviceId").value == id) {
            resetForm();
        }

        await getServices();

    } catch (error) {

        notify(error.message, "error");
    }
}

// SEARCH - CUSTOMER, VEHICLE AND STATUS
async function searchServices() {

    const customer = $("searchCustomer").value.trim();
    const vehicle = $("searchVehicle").value.trim();
    const status = $("searchStatus").value;

    const urls = [];

    if (customer) {
        urls.push(
            `${API}/customer/${encodeURIComponent(customer)}`
        );
    }

    if (vehicle) {
        urls.push(
            `${API}/vehicle/${encodeURIComponent(vehicle)}`
        );
    }

    if (status) {
        urls.push(
            `${API}/status/${encodeURIComponent(status)}`
        );
    }

    try {

        if (urls.length === 0) {
            await getServices();
            return;
        }

        const results = await Promise.all(
            urls.map(url => api(url))
        );

        const filtered = results[0].filter(service =>
            results.every(list =>
                list.some(item => item.id === service.id)
            )
        );

        displayServices(filtered);

        notify(filtered.length + " matching services found.");

    } catch (error) {

        notify(error.message, "error");
    }
}

// PENDING SERVICES
async function showPending(event) {

    if (event) event.preventDefault();

    try {

        const result = await api(`${API}/pending`);

        displayServices(result);

        notify("Showing all pending services.");

        $("records").scrollIntoView({
            behavior: "smooth"
        });

    } catch (error) {

        notify(error.message, "error");
    }
}

// CLEAR FILTERS
function clearFilters() {

    $("searchCustomer").value = "";
    $("searchVehicle").value = "";
    $("searchStatus").value = "";

    getServices();
}

// RESET FORM
function resetForm() {

    $("serviceFormElement").reset();

    $("serviceId").value = "";

    $("saveBtn").hidden = false;
    $("updateBtn").hidden = true;

    $("formMode").textContent = "NEW SERVICE";
}

// INITIAL LOAD
getServices();
