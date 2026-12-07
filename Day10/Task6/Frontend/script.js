
const API = "http://localhost:3333/api/orders";

let allOrders = [];

// Set today's date
document.getElementById("todayDate").textContent =
    new Date().toLocaleDateString("en-IN", {
        day: "2-digit",
        month: "short",
        year: "numeric"
    });

// Default order date
document.getElementById("orderDate").value =
    new Date().toISOString().split("T")[0];

// Show different input types for search
document.getElementById("searchType").addEventListener("change", function () {
    const input = document.getElementById("searchValue");

    if (this.value === "date") {
        input.type = "date";
        input.placeholder = "";
    } else if (this.value === "id") {
        input.type = "number";
        input.placeholder = "Enter order ID";
    } else {
        input.type = "text";
        input.placeholder = this.value === "status"
            ? "PENDING / PREPARING / DELIVERED / CANCELLED"
            : "Enter customer name";
    }

    input.value = "";
});

// Calculate total amount while typing
document.getElementById("quantity").addEventListener("input", calculateTotal);
document.getElementById("price").addEventListener("input", calculateTotal);

function calculateTotal() {
    const quantity = Number(document.getElementById("quantity").value);
    const price = Number(document.getElementById("price").value);

    const total = quantity > 0 && price > 0 ? quantity * price : 0;

    document.getElementById("totalPreview").textContent =
        "₹" + total.toFixed(2);
}

// Safe HTML display
function escapeHTML(value) {
    return String(value ?? "").replace(/[&<>"']/g, function (char) {
        return {
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#39;"
        }[char];
    });
}

// API error handling
async function apiRequest(url, options = {}) {
    let response;

    try {
        response = await fetch(url, options);
    } catch (error) {
        throw new Error(
            "Cannot connect to backend. Check whether Spring Boot is running on port 3333."
        );
    }

    const text = await response.text();
    let data = text;

    try {
        data = text ? JSON.parse(text) : null;
    } catch (error) {
        // Keep normal text response
    }

    if (!response.ok) {
        let message = typeof data === "string"
            ? data
            : data?.message || data?.error || JSON.stringify(data);

        throw new Error(message || "Request failed");
    }

    return data;
}

// Load all orders
async function loadOrders() {
    const table = document.getElementById("ordersTable");

    table.innerHTML =
        '<tr><td colspan="10" class="empty-row">Loading orders...</td></tr>';

    try {
        const data = await apiRequest(API);
        allOrders = Array.isArray(data) ? data : [];

        displayOrders(allOrders);
        updateStatistics(allOrders);

        showMessage("tableMessage", "Orders loaded successfully.", "success");
        showMessage("searchMessage", "", "");
    } catch (error) {
        table.innerHTML =
            `<tr><td colspan="10" class="empty-row">${escapeHTML(error.message)}</td></tr>`;

        updateStatistics([]);
        showMessage("tableMessage", error.message, "error");
    }
}

// Display orders in table
function displayOrders(orders) {
    const table = document.getElementById("ordersTable");

    if (!orders || orders.length === 0) {
        table.innerHTML =
            '<tr><td colspan="10" class="empty-row">🍽 No food orders found.</td></tr>';
        return;
    }

    table.innerHTML = orders.map(order => {
        const status = (order.orderStatus || "PENDING").toUpperCase();
        const statusClass = {
            PENDING: "status-pending",
            PREPARING: "status-preparing",
            DELIVERED: "status-delivered",
            CANCELLED: "status-cancelled"
        }[status] || "status-pending";

        return `
            <tr>
                <td class="order-number">#${escapeHTML(order.id)}</td>
                <td class="customer-name">${escapeHTML(order.customerName)}</td>
                <td>${escapeHTML(order.phoneNumber)}</td>
                <td class="food-name">${escapeHTML(order.foodName)}</td>
                <td>${escapeHTML(order.quantity)}</td>
                <td>₹${Number(order.price || 0).toFixed(2)}</td>
                <td><b>₹${Number(order.totalAmount ?? (order.quantity * order.price) ?? 0).toFixed(2)}</b></td>
                <td>${escapeHTML(order.orderDate || "-")}</td>
                <td>
                    <span class="status ${statusClass}">
                        ${escapeHTML(status)}
                    </span>
                </td>
                <td>
                    <button class="action-btn edit-btn"
                        onclick="editOrder(${Number(order.id)})">Edit</button>
                    <button class="action-btn delete-btn"
                        onclick="deleteOrder(${Number(order.id)})">Delete</button>
                </td>
            </tr>
        `;
    }).join("");
}

// Update dashboard cards
function updateStatistics(orders) {
    document.getElementById("totalOrders").textContent = orders.length;

    document.getElementById("pendingOrders").textContent =
        orders.filter(o => (o.orderStatus || "").toUpperCase() === "PENDING").length;

    document.getElementById("preparingOrders").textContent =
        orders.filter(o => (o.orderStatus || "").toUpperCase() === "PREPARING").length;

    document.getElementById("deliveredOrders").textContent =
        orders.filter(o => (o.orderStatus || "").toUpperCase() === "DELIVERED").length;
}

// Add or update order
document.getElementById("foodOrderForm").addEventListener("submit", async function (event) {
    event.preventDefault();

    const id = document.getElementById("orderId").value;

    const customerName = document.getElementById("customerName").value.trim();
    const phoneNumber = document.getElementById("phoneNumber").value.trim();
    const foodName = document.getElementById("foodName").value.trim();
    const quantityValue = document.getElementById("quantity").value;
    const priceValue = document.getElementById("price").value;

    if (!customerName || !phoneNumber || !foodName ||
        !quantityValue || !priceValue) {
        showMessage("formMessage", "Please fill all required fields.", "error");
        return;
    }

    const quantity = Number(quantityValue);
    const price = Number(priceValue);

    if (!Number.isInteger(quantity) || quantity < 1 || price <= 0 ||
        !Number.isFinite(price)) {
        showMessage("formMessage", "Enter a valid quantity and price.", "error");
        return;
    }

    const order = {
        customerName: customerName,
        phoneNumber: phoneNumber,
        foodName: foodName,
        quantity: quantity,
        price: price,
        orderDate: document.getElementById("orderDate").value || null,
        orderStatus: document.getElementById("orderStatus").value
    };

    const button = document.getElementById("submitBtn");
    button.disabled = true;
    button.textContent = "Please wait...";

    try {
        if (id) {
            await apiRequest(`${API}/${id}`, {
                method: "PUT",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(order)
            });

            showMessage("formMessage", "Order updated successfully!", "success");
        } else {
            await apiRequest(API, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(order)
            });

            showMessage("formMessage", "New food order placed successfully!", "success");
        }

        resetForm();
        await loadOrders();

    } catch (error) {
        showMessage("formMessage", error.message, "error");
    } finally {
        button.disabled = false;
        button.textContent = id ? "Update Order" : "＋ Place Order";
    }
});

// Edit order
async function editOrder(id) {
    try {
        const order = await apiRequest(`${API}/${id}`);

        document.getElementById("orderId").value = order.id;
        document.getElementById("customerName").value = order.customerName || "";
        document.getElementById("phoneNumber").value = order.phoneNumber || "";
        document.getElementById("foodName").value = order.foodName || "";
        document.getElementById("quantity").value = order.quantity ?? "";
        document.getElementById("price").value = order.price ?? "";
        document.getElementById("orderDate").value = order.orderDate || "";
        document.getElementById("orderStatus").value =
            (order.orderStatus || "PENDING").toUpperCase();

        document.getElementById("formTitle").textContent = "Update Food Order";
        document.getElementById("submitBtn").textContent = "Update Order";

        calculateTotal();

        document.getElementById("orderForm").scrollIntoView({
            behavior: "smooth"
        });

        showMessage("formMessage", `Editing order #${id}`, "success");

    } catch (error) {
        showMessage("tableMessage", error.message, "error");
    }
}

// Delete order
async function deleteOrder(id) {
    if (!confirm(`Are you sure you want to delete order #${id}?`)) {
        return;
    }

    try {
        const result = await apiRequest(`${API}/${id}`, {
            method: "DELETE"
        });

        showMessage(
            "tableMessage",
            typeof result === "string" ? result : "Order deleted successfully.",
            "success"
        );

        await loadOrders();

    } catch (error) {
        showMessage("tableMessage", error.message, "error");
    }
}

// Search orders
async function searchOrders() {
    const type = document.getElementById("searchType").value;
    const value = document.getElementById("searchValue").value.trim();

    if (!value) {
        showMessage("searchMessage", "Please enter a search value.", "error");
        return;
    }

    let url = API;

    if (type === "customer") {
        url += "/customer/" + encodeURIComponent(value);
    } else if (type === "status") {
        const status = value.toUpperCase();

        if (!["PENDING", "PREPARING", "DELIVERED", "CANCELLED"].includes(status)) {
            showMessage("searchMessage", "Enter a valid order status.", "error");
            return;
        }

        url += "/status/" + encodeURIComponent(status);

    } else if (type === "date") {
        if (!/^\d{4}-\d{2}-\d{2}$/.test(value) ||
            Number.isNaN(Date.parse(value + "T00:00:00"))) {
            showMessage("searchMessage", "Select a valid date.", "error");
            return;
        }

        url += "/date/" + encodeURIComponent(value);

    } else if (type === "id") {
        if (!/^\d+$/.test(value) || Number(value) < 1) {
            showMessage("searchMessage", "Enter a valid order ID.", "error");
            return;
        }

        url += "/" + encodeURIComponent(value);
    }

    try {
        const data = await apiRequest(url);

        const results = type === "id"
            ? (data ? [data] : [])
            : data;

        displayOrders(results);
        updateStatistics(results);

        showMessage(
            "searchMessage",
            `${results.length} order(s) found.`,
            "success"
        );

        document.getElementById("orders").scrollIntoView({
            behavior: "smooth"
        });

    } catch (error) {
        displayOrders([]);
        updateStatistics([]);
        showMessage("searchMessage", error.message, "error");
    }
}

// Clear form
function resetForm() {
    document.getElementById("foodOrderForm").reset();
    document.getElementById("orderId").value = "";

    document.getElementById("formTitle").textContent = "Create New Order";
    document.getElementById("submitBtn").textContent = "＋ Place Order";

    document.getElementById("orderDate").value =
        new Date().toISOString().split("T")[0];

    document.getElementById("totalPreview").textContent = "₹0.00";

    showMessage("formMessage", "", "");
}

// Show success and error messages
function showMessage(elementId, message, type) {
    const element = document.getElementById(elementId);
    element.textContent = message;
    element.className = "message " + type;
}

// Load orders when page opens
loadOrders();
