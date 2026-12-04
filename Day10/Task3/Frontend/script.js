
const API_URL = "http://localhost:2121/api/products";

let allProducts = [];

// FETCH PRODUCTS FROM BACKEND
async function fetchProducts() {

    const table = document.getElementById("productTable");

    table.innerHTML = `
        <tr>
            <td colspan="7" class="loading">
                Loading products...
            </td>
        </tr>
    `;

    try {

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to fetch products");
        }

        const data = await response.json();

        // API response should be an array
        allProducts = Array.isArray(data) ? data :
                      Array.isArray(data.products) ? data.products : [];

        updateDashboard();
        displayProducts(allProducts);

    } catch (error) {

        console.error("API Error:", error);

        table.innerHTML = `
            <tr>
                <td colspan="7" class="empty">
                    Unable to load products. Check your backend server.
                </td>
            </tr>
        `;

    }
}

// UPDATE DASHBOARD CARDS
function updateDashboard() {

    const total = allProducts.length;

    const available = allProducts.filter(
        product => product.availability === true
    ).length;

    const categories = new Set(
        allProducts
            .map(product => product.category)
            .filter(Boolean)
    ).size;

    const inventoryValue = allProducts.reduce(
        (sum, product) =>
            sum + (Number(product.price) || 0) *
                  (Number(product.quantity) || 0),
        0
    );

    document.getElementById("totalProducts").textContent = total;

    document.getElementById("availableProducts").textContent = available;

    document.getElementById("totalCategories").textContent = categories;

    document.getElementById("inventoryValue").textContent =
        "₹" + inventoryValue.toLocaleString("en-IN", {
            maximumFractionDigits: 2
        });

}

// DISPLAY PRODUCTS IN TABLE
function displayProducts(products) {

    const table = document.getElementById("productTable");

    document.getElementById("productCount").textContent =
        `Showing ${products.length} products`;

    if (products.length === 0) {

        table.innerHTML = `
            <tr>
                <td colspan="7" class="empty">
                    No products found.
                </td>
            </tr>
        `;

        return;
    }

    table.innerHTML = products.map(product => {

        const isAvailable = product.availability === true;

        return `
            <tr>

                <td>
                    <span class="product-name">
                        ${escapeHTML(product.productName || "Unnamed Product")}
                    </span>
                    <span class="product-id">
                        ID: ${escapeHTML(product.id ?? "N/A")}
                    </span>
                </td>

                <td>
                    ${escapeHTML(product.brand || "N/A")}
                </td>

                <td>
                    ${escapeHTML(product.category || "N/A")}
                </td>

                <td>
                    ₹${Number(product.price || 0).toLocaleString("en-IN")}
                </td>

                <td>
                    ${Number(product.quantity || 0)}
                </td>

                <td>
                    ${escapeHTML(product.supplierName || "N/A")}
                </td>

                <td>
                    <span class="status ${
                        isAvailable ? "available" : "unavailable"
                    }">
                        ${isAvailable ? "AVAILABLE" : "UNAVAILABLE"}
                    </span>
                </td>

            </tr>
        `;

    }).join("");

}

// PREVENT HTML INJECTION FROM API VALUES
function escapeHTML(value) {

    return String(value).replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#039;"
    })[char]);

}

// SEARCH PRODUCTS
document.getElementById("searchInput").addEventListener(
    "input",
    filterProducts
);

// FILTER BY AVAILABILITY
document.getElementById("statusFilter").addEventListener(
    "change",
    filterProducts
);

function filterProducts() {

    const searchValue = document
        .getElementById("searchInput")
        .value.toLowerCase()
        .trim();

    const statusValue = document
        .getElementById("statusFilter")
        .value;

    const filteredProducts = allProducts.filter(product => {

        const searchableText = [
            product.productName,
            product.brand,
            product.category,
            product.supplierName
        ].join(" ").toLowerCase();

        const matchesSearch = searchableText.includes(searchValue);

        const matchesStatus =
            statusValue === "all" ||
            String(product.availability) === statusValue;

        return matchesSearch && matchesStatus;

    });

    displayProducts(filteredProducts);

}

// REFRESH PRODUCTS
function refreshProducts() {
    fetchProducts();
}

// LOAD DATA WHEN PAGE OPENS
document.addEventListener("DOMContentLoaded", fetchProducts);
