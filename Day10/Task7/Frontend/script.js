const API_URL = "http://localhost:3010/api/bookings";

let allBookings = [];

async function getBookings() {

    const table = document.getElementById("bookingTable");
    const message = document.getElementById("message");

    table.innerHTML = `
        <tr>
            <td colspan="9">Loading bookings...</td>
        </tr>
    `;

    message.innerText = "";

    try {

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Server Error: " + response.status);
        }

        const data = await response.json();

        if (!Array.isArray(data)) {
            throw new Error("API response is not a booking list");
        }

        allBookings = data;

        displayBookings(allBookings);

    } catch (error) {

        console.error("API Connection Error:", error);

        table.innerHTML = `
            <tr>
                <td colspan="9">Unable to load booking details</td>
            </tr>
        `;

        message.innerText =
            "Backend connection failed: " + error.message;
    }
}


function displayBookings(bookings) {

    const table = document.getElementById("bookingTable");

    table.innerHTML = "";

    if (bookings.length === 0) {

        table.innerHTML = `
            <tr>
                <td colspan="9">No booking records found</td>
            </tr>
        `;

        return;
    }

    bookings.forEach(booking => {

        const row = document.createElement("tr");

        const values = [
            booking.id,
            booking.customerName,
            booking.phoneNumber,
            booking.roomNumber,
            booking.roomType,
            booking.checkInDate,
            booking.checkOutDate,
            booking.numberOfGuests
        ];

        values.forEach(value => {

            const td = document.createElement("td");

            td.textContent = value ?? "-";

            row.appendChild(td);

        });

        const statusCell = document.createElement("td");

        const badge = document.createElement("span");

        const status = (booking.bookingStatus || "PENDING")
            .toUpperCase();

        badge.className = "status " +
            (status === "CONFIRMED" ? "confirmed" :
             status === "CANCELLED" ? "cancelled" : "pending");

        badge.textContent = status;

        statusCell.appendChild(badge);

        row.appendChild(statusCell);

        table.appendChild(row);

    });
}


function searchBookings() {

    const value = document
        .getElementById("searchInput")
        .value.toLowerCase();

    const filtered = allBookings.filter(b =>

        String(b.customerName || "").toLowerCase().includes(value) ||

        String(b.roomNumber || "").toLowerCase().includes(value) ||

        String(b.bookingStatus || "").toLowerCase().includes(value)

    );

    displayBookings(filtered);
}


window.addEventListener("DOMContentLoaded", getBookings);