
const API = "http://localhost:1005/api/books";

const $ = id => document.getElementById(id);

let allBooks = [];

// API CONNECTION

async function api(url, method = "GET", data = null) {

    const options = {
        method: method,
        headers: {
            "Accept": "application/json"
        }
    };

    if (data !== null) {
        options.headers["Content-Type"] = "application/json";
        options.body = JSON.stringify(data);
    }

    let response;

    try {

        response = await fetch(url, options);

    } catch (error) {

        throw new Error(
            "Cannot connect to backend. Check whether Spring Boot is running on port 1005."
        );
    }

    const text = await response.text();

    let result = text;

    try {
        result = text ? JSON.parse(text) : null;
    } catch (error) {
        // Keep plain text responses.
    }

    if (!response.ok) {

        const message =
            result?.message ||
            result?.error ||
            (typeof result === "string" ? result : "Request failed");

        throw new Error(message);
    }

    return result;
}

// DISPLAY MESSAGE

function showMessage(message, type = "success") {

    $("message").textContent = message;
    $("message").className = "message " + type;

    setTimeout(() => {
        $("message").textContent = "";
    }, 4000);
}

// GET FORM DATA

function getFormData() {

    return {

        bookTitle: $("bookTitle").value.trim(),

        authorName: $("authorName").value.trim(),

        category: $("category").value,

        publisher: $("publisher").value.trim(),

        price: $("price").value,

        totalCopies: $("totalCopies").value,

        availableCopies: $("availableCopies").value
    };
}

// VALIDATE BOOK

function validateBook(book) {

    if (!book.bookTitle) {
        throw new Error("Book title is required");
    }

    if (!book.authorName) {
        throw new Error("Author name is required");
    }

    if (!book.category) {
        throw new Error("Please select a category");
    }

    if (
        book.price.trim() === "" ||
        !Number.isFinite(Number(book.price)) ||
        Number(book.price) < 0
    ) {
        throw new Error("Enter a valid book price");
    }

    if (
        book.totalCopies.trim() === "" ||
        !Number.isInteger(Number(book.totalCopies)) ||
        Number(book.totalCopies) < 0
    ) {
        throw new Error("Enter valid total copies");
    }

    if (
        book.availableCopies.trim() === "" ||
        !Number.isInteger(Number(book.availableCopies)) ||
        Number(book.availableCopies) < 0
    ) {
        throw new Error("Enter valid available copies");
    }

    if (Number(book.availableCopies) > Number(book.totalCopies)) {
        throw new Error("Available copies cannot exceed total copies");
    }

    // Convert number fields into proper JSON numbers.

    book.price = Number(book.price);
    book.totalCopies = Number(book.totalCopies);
    book.availableCopies = Number(book.availableCopies);
}

// SAFE HTML

function safe(value) {

    return String(value ?? "").replace(/[&<>"']/g, char => ({

        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"

    })[char]);
}

// CURRENCY FORMAT

function formatPrice(value) {

    return Number(value || 0).toLocaleString("en-IN", {

        style: "currency",
        currency: "INR",
        minimumFractionDigits: 2

    });
}

// UPDATE DASHBOARD

function updateDashboard(data) {

    $("totalBooks").textContent = data.length;

    $("availableBooks").textContent =
        data.filter(book => Number(book.availableCopies) > 0).length;

    $("unavailableBooks").textContent =
        data.filter(book => Number(book.availableCopies) === 0).length;

    const total = data.reduce(
        (sum, book) => sum + Number(book.totalCopies || 0),
        0
    );

    $("totalCopies").textContent = total;
}

// DISPLAY BOOKS

function displayBooks(data) {

    const tbody = $("bookData");

    tbody.innerHTML = "";

    if (!data || data.length === 0) {

        tbody.innerHTML = `
            <tr>
                <td colspan="9" class="empty">
                    No books found in the library.
                </td>
            </tr>
        `;
    }

    data.forEach(book => {

        const available = Number(book.availableCopies) > 0;

        const status = available ? "Available" : "Unavailable";

        const row = document.createElement("tr");

        row.innerHTML = `

            <td>#${safe(book.id)}</td>

            <td class="book-title">
                ${safe(book.bookTitle)}
            </td>

            <td class="author-name">
                ${safe(book.authorName)}
            </td>

            <td>${safe(book.category)}</td>

            <td>${safe(book.publisher)}</td>

            <td class="price">
                ${formatPrice(book.price)}
            </td>

            <td class="copies">
                ${safe(book.availableCopies)} /
                ${safe(book.totalCopies)}
            </td>

            <td>
                <span class="status ${available ? "in-stock" : "out-stock"}">
                    ${status}
                </span>
            </td>

            <td>

                <button class="action-button edit-button"
                    data-action="edit"
                    data-id="${safe(book.id)}">
                    Edit
                </button>

                <button class="action-button delete-button"
                    data-action="delete"
                    data-id="${safe(book.id)}">
                    Delete
                </button>

            </td>
        `;

        tbody.appendChild(row);
    });

    $("recordCount").textContent = data.length + " books";
}

// GET ALL BOOKS

async function getBooks() {

    try {

        const data = await api(API);

        if (!Array.isArray(data)) {
            throw new Error("Invalid response received from the server");
        }

        allBooks = data;

        displayBooks(allBooks);

        updateDashboard(allBooks);

    } catch (error) {

        showMessage(error.message, "error");

        $("bookData").innerHTML = `
            <tr>
                <td colspan="9" class="empty">
                    ${safe(error.message)}
                </td>
            </tr>
        `;
    }
}

// POST - ADD BOOK

$("bookFormElement").addEventListener("submit", async event => {

    event.preventDefault();

    try {

        const book = getFormData();

        validateBook(book);

        await api(API, "POST", book);

        showMessage("Book added successfully!");

        resetForm();

        await getBooks();

    } catch (error) {

        showMessage(error.message, "error");
    }

});

// GET BY ID AND LOAD EDIT FORM

async function editBook(id) {

    try {

        const book = await api(`${API}/${id}`);

        $("bookId").value = book.id;

        $("bookTitle").value = book.bookTitle ?? "";

        $("authorName").value = book.authorName ?? "";

        $("category").value = book.category ?? "";

        $("publisher").value = book.publisher ?? "";

        $("price").value = book.price ?? "";

        $("totalCopies").value = book.totalCopies ?? "";

        $("availableCopies").value = book.availableCopies ?? "";

        $("formTitle").textContent = "Update Book Details";

        $("saveBtn").classList.add("hidden");

        $("updateBtn").classList.remove("hidden");

        $("bookForm").scrollIntoView({
            behavior: "smooth"
        });

    } catch (error) {

        showMessage(error.message, "error");
    }
}

// PUT - UPDATE BOOK

$("updateBtn").addEventListener("click", async () => {

    try {

        const id = $("bookId").value;

        if (!id) {
            throw new Error("Select a book to update");
        }

        const book = getFormData();

        validateBook(book);

        await api(`${API}/${id}`, "PUT", book);

        showMessage("Book updated successfully!");

        resetForm();

        await getBooks();

    } catch (error) {

        showMessage(error.message, "error");
    }

});

// DELETE BOOK

async function deleteBook(id) {

    if (!confirm("Are you sure you want to delete this book?")) {
        return;
    }

    try {

        const result = await api(`${API}/${id}`, "DELETE");

        showMessage(
            typeof result === "string"
                ? result
                : "Book deleted successfully!"
        );

        await getBooks();

    } catch (error) {

        showMessage(error.message, "error");
    }
}

// TABLE ACTION BUTTONS

$("bookData").addEventListener("click", event => {

    const button = event.target.closest("button[data-action]");

    if (!button) return;

    const id = button.dataset.id;

    const action = button.dataset.action;

    if (action === "edit") {
        editBook(id);
    }

    if (action === "delete") {
        deleteBook(id);
    }

});

// SEARCH BOOKS

$("searchBtn").addEventListener("click", async () => {

    try {

        const mode = $("searchMode").value;

        const value = $("searchValue").value.trim();

        if (!mode) {
            throw new Error("Please select a search category");
        }

        let result;

        if (mode === "available") {

            result = await api(`${API}/available`);

        } else if (mode === "unavailable") {

            result = await api(`${API}/unavailable`);

        } else {

            if (!value) {
                throw new Error("Please enter a search value");
            }

            if (mode === "id") {

                if (!/^\d+$/.test(value)) {
                    throw new Error("Enter a valid book ID");
                }

                result = await api(`${API}/${encodeURIComponent(value)}`);

                result = [result];

            } else if (mode === "author") {

                result = await api(
                    `${API}/author/${encodeURIComponent(value)}`
                );

            } else if (mode === "category") {

                result = await api(
                    `${API}/category/${encodeURIComponent(value)}`
                );

            }

        }

        if (!Array.isArray(result)) {
            throw new Error("Invalid book data received from backend");
        }

        displayBooks(result);

        showMessage("Book search completed successfully!");

    } catch (error) {

        displayBooks([]);

        showMessage(error.message, "error");
    }

});

// CLEAR SEARCH

$("clearSearchBtn").addEventListener("click", () => {

    $("searchMode").value = "";

    $("searchValue").value = "";

    displayBooks(allBooks);

});

// RESET FORM

function resetForm() {

    $("bookFormElement").reset();

    $("bookId").value = "";

    $("formTitle").textContent = "Add New Book";

    $("saveBtn").classList.remove("hidden");

    $("updateBtn").classList.add("hidden");

}

$("resetBtn").addEventListener("click", resetForm);

// REFRESH

$("refreshBtn").addEventListener("click", getBooks);

// INITIAL LOAD

getBooks();
