
const API = "http://localhost:1111/api/bookings";

let bookings = [];
let notificationTimer;

// SHORTCUT
const $ = id => document.getElementById(id);


// =====================================
// 1. API CONNECTION
// =====================================

async function apiRequest(url, method = "GET", data = null) {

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
            "Cannot connect to backend. Start your Spring Boot application on port 1111."
        );
    }

    const result = await response.text();

    if (!response.ok) {

        let message = result;

        try {
            const json = JSON.parse(result);
            message = json.message || json.error || result;
        } catch (e) {}

        throw new Error(
            message || `Request failed with status ${response.status}`
        );
    }

    if (!result) return null;

    try {
        return JSON.parse(result);
    } catch (e) {
        return result;
    }
}


// =====================================
// 2. NOTIFICATION SYSTEM
// =====================================

function notify(message, type = "success") {

    const box = $("message");

    box.textContent = message;
    box.className = "notification " + type;

    clearTimeout(notificationTimer);

    notificationTimer = setTimeout(() => {
        box.className = "notification";
    }, 6000);
}


// =====================================
// 3. FORM DATA
// =====================================

function getFormData() {

    return {
        customerName: $("customerName").value.trim(),
        phoneNumber: $("phoneNumber").value.trim(),
        roomNumber: $("roomNumber").value.trim(),
        roomType: $("roomType").value,
        checkInDate: $("checkInDate").value,
        checkOutDate: $("checkOutDate").value,
        numberOfGuests: Number($("numberOfGuests").value),
        bookingStatus: $("bookingStatus").value
    };
}


// =====================================
// 4. FORM VALIDATION
// =====================================

function validateBooking(data) {

    if (!data.customerName ||
        !data.phoneNumber ||
        !data.roomNumber ||
        !data.roomType ||
        !data.checkInDate ||
        !data.checkOutDate) {

        throw new Error("Please complete all required fields.");
    }

    if (!/^[0-9]{10}$/.test(data.phoneNumber)) {
        throw new Error("Enter a valid 10-digit phone number.");
    }

    if (data.numberOfGuests < 1 ||
        !Number.isInteger(data.numberOfGuests)) {

        throw new Error("Enter a valid number of guests.");
    }

    if (data.checkOutDate <= data.checkInDate) {
        throw new Error("Check-out date must be after check-in date.");
    }
}


// =====================================
// 5. POST - CREATE BOOKING
// =====================================

$("bookingFormElement").addEventListener("submit", async function(e) {

    e.preventDefault();

    const button = $("saveBtn");

    button.disabled = true;
    button.textContent = "Creating Reservation...";

    try {

        const data = getFormData();

        validateBooking(data);

        const result = await apiRequest(API, "POST", data);

        notify(
            `Reservation created successfully! Booking ID: ${result.id}`,
            "success"
        );

        resetForm();

        await getBookings();

        $("reservations").scrollIntoView({
            behavior: "smooth"
        });

    } catch (error) {

        notify(error.message, "error");

    } finally {

        button.disabled = false;
        button.textContent = "＋ Create Reservation";
    }

});


// =====================================
// 6. GET - FETCH ALL BOOKINGS
// =====================================

async function getBookings() {

    const tbody = $("bookingData");

    tbody.innerHTML = `
        <tr>
            <td colspan="9" class="empty-state">
                Loading reservations...
            </td>
        </tr>`;

    try {

        const data = await apiRequest(API);

        bookings = Array.isArray(data) ? data : [];

        displayBookings(bookings);

        updateDashboard(bookings);

    } catch (error) {

        tbody.innerHTML = `
            <tr>
                <td colspan="9" class="empty-state">
                    ${escapeHTML(error.message)}
                </td>
            </tr>`;

        notify(error.message, "error");
    }
}


// =====================================
// 7. DISPLAY BOOKING TABLE
// =====================================

function displayBookings(data) {

    const tbody = $("bookingData");

    $("recordCount").textContent =
        `${data.length} record${data.length === 1 ? "" : "s"}`;

    if (!data.length) {

        tbody.innerHTML = `
            <tr>
                <td colspan="9" class="empty-state">
                    No reservations found.
                </td>
            </tr>`;

        return;
    }

    tbody.innerHTML = data.map(b => {

        const status = (b.bookingStatus || "UNKNOWN").toUpperCase();

        return `
            <tr>

                <td class="booking-id">
                    #${Number(b.id)}
                </td>

                <td class="guest-name">
                    ${escapeHTML(b.customerName)}
                </td>

                <td>
                    ${escapeHTML(b.phoneNumber)}
                </td>

                <td>
                    ${escapeHTML(b.roomNumber)}
                    <br>
                    <small>${escapeHTML(b.roomType)}</small>
                </td>

                <td>${escapeHTML(b.checkInDate)}</td>

                <td>${escapeHTML(b.checkOutDate)}</td>

                <td>${Number(b.numberOfGuests)}</td>

                <td>
                    <span class="status ${status}">
                        ${escapeHTML(status)}
                    </span>
                </td>

                <td>
                    <div class="action-group">

                        <button class="action-btn edit-btn"
                            onclick="editBooking(${Number(b.id)})">
                            Edit
                        </button>

                        <button class="action-btn delete-btn"
                            onclick="deleteBooking(${Number(b.id)})">
                            Delete
                        </button>

                        ${status !== "CANCELLED" ? `
                            <button class="action-btn cancel-btn"
                                onclick="cancelBooking(${Number(b.id)})">
                                Cancel
                            </button>
                        ` : ""}

                    </div>
                </td>

            </tr>
        `;

    }).join("");
}


// =====================================
// 8. SAFE HTML
// =====================================

function escapeHTML(value) {

    return String(value ?? "").replace(/[&<>"']/g, character => {

        return {
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#39;"
        }[character];

    });
}


// =====================================
// 9. DASHBOARD STATISTICS
// =====================================

function updateDashboard(data) {

    $("total").textContent = data.length;

    $("confirmed").textContent = data.filter(
        b => b.bookingStatus?.toUpperCase() === "CONFIRMED"
    ).length;

    $("cancelled").textContent = data.filter(
        b => b.bookingStatus?.toUpperCase() === "CANCELLED"
    ).length;

    $("active").textContent = data.filter(
        b => b.bookingStatus?.toUpperCase() !== "CANCELLED"
    ).length;
}


// =====================================
// 10. GET BY ID - EDIT BOOKING
// =====================================

async function editBooking(id) {

    try {

        const b = await apiRequest(`${API}/${id}`);

        $("bookingId").value = b.id;

        $("customerName").value = b.customerName || "";
        $("phoneNumber").value = b.phoneNumber || "";
        $("roomNumber").value = b.roomNumber || "";
        $("roomType").value = b.roomType || "";

        $("checkInDate").value = b.checkInDate || "";
        $("checkOutDate").value = b.checkOutDate || "";

        $("numberOfGuests").value = b.numberOfGuests;

        $("bookingStatus").value =
            b.bookingStatus || "CONFIRMED";

        $("saveBtn").hidden = true;
        $("updateBtn").hidden = false;

        $("formMode").textContent = "EDIT BOOKING";
        $("formTitle").textContent = "Update Reservation";

        $("bookingForm").scrollIntoView({
            behavior: "smooth"
        });

        notify(`Booking #${id} loaded for editing.`, "info");

    } catch (error) {

        notify(error.message, "error");
    }
}


// =====================================
// 11. PUT - UPDATE BOOKING
// =====================================

async function updateBooking() {

    const id = $("bookingId").value;

    if (!id) {
        notify("Please select a booking first.", "error");
        return;
    }

    const button = $("updateBtn");

    button.disabled = true;
    button.textContent = "Updating...";

    try {

        const data = getFormData();

        validateBooking(data);

        await apiRequest(`${API}/${id}`, "PUT", data);

        notify(`Booking #${id} updated successfully!`);

        resetForm();

        await getBookings();

    } catch (error) {

        notify(error.message, "error");

    } finally {

        button.disabled = false;
        button.textContent = "Save Changes";
    }
}


// =====================================
// 12. DELETE - REMOVE BOOKING
// =====================================

async function deleteBooking(id) {

    const confirmed = confirm(
        `Are you sure you want to permanently delete booking #${id}?`
    );

    if (!confirmed) return;

    try {

        const result = await apiRequest(
            `${API}/${id}`,
            "DELETE"
        );

        notify(result || "Booking deleted successfully!");

        if (Number($("bookingId").value) === id) {
            resetForm();
        }

        await getBookings();

    } catch (error) {

        notify(error.message, "error");
    }
}


// =====================================
// 13. CANCEL BOOKING
// =====================================

async function cancelBooking(id) {

    if (!confirm(`Cancel reservation #${id}?`)) return;

    try {

        await apiRequest(
            `${API}/cancel/${id}`,
            "PUT"
        );

        notify("Reservation cancelled successfully!");

        await getBookings();

    } catch (error) {

        notify(error.message, "error");
    }
}


// =====================================
// 14. SEARCH AND FILTER
// =====================================

async function searchBookings() {

    const name = $("searchName").value.trim();
    const status = $("searchStatus").value;
    const room = $("searchRoom").value.trim();

    const urls = [];

    if (name) {
        urls.push(
            `${API}/customer/${encodeURIComponent(name)}`
        );
    }

    if (status) {
        urls.push(
            `${API}/status/${encodeURIComponent(status)}`
        );
    }

    if (room) {
        urls.push(
            `${API}/room/${encodeURIComponent(room)}`
        );
    }

    try {

        if (urls.length === 0) {
            await getBookings();
            return;
        }

        const results = await Promise.all(
            urls.map(url => apiRequest(url))
        );

        const filtered = results[0].filter(booking =>

            results.every(list =>

                list.some(item => item.id === booking.id)

            )
        );

        displayBookings(filtered);

        notify(`${filtered.length} matching reservation(s) found.`, "info");

    } catch (error) {

        notify(error.message, "error");
    }
}


// =====================================
// 15. CLEAR SEARCH
// =====================================

function clearSearch() {

    $("searchName").value = "";
    $("searchStatus").value = "";
    $("searchRoom").value = "";

    getBookings();
}


// =====================================
// 16. RESET FORM
// =====================================

function resetForm() {

    $("bookingFormElement").reset();

    $("bookingId").value = "";

    $("numberOfGuests").value = 1;
    $("bookingStatus").value = "CONFIRMED";

    $("saveBtn").hidden = false;
    $("updateBtn").hidden = true;

    $("formMode").textContent = "NEW BOOKING";
    $("formTitle").textContent = "Create New Reservation";
}


// =====================================
// 17. INITIAL APPLICATION LOAD
// =====================================

document.addEventListener("DOMContentLoaded", () => {

    getBookings();

});
