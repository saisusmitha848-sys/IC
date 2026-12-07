
const API = "http://localhost:4010/api/accounts";

const $ = id => document.getElementById(id);

let accounts = [];

// API CONNECTION

async function api(url, method = "GET", data = null) {
    const options = {
        method,
        headers: {
            "Content-Type": "application/json"
        }
    };

    if (data !== null) {
        options.body = JSON.stringify(data);
    }

    const response = await fetch(url, options);
    const text = await response.text();

    if (!response.ok) {
        let message = text || "Request failed";

        try {
            const errorData = JSON.parse(text);
            message = errorData.message || errorData.error || text;
        } catch (e) {}

        throw new Error(message);
    }

    if (!text) return null;

    try {
        return JSON.parse(text);
    } catch (e) {
        return text;
    }
}

// MESSAGE

function showMessage(message, type = "success") {
    $("message").textContent = message;
    $("message").className = "message " + type;

    setTimeout(() => {
        $("message").textContent = "";
    }, 4000);
}

// FORM DATA

function getFormData() {
    return {
        accountHolderName: $("accountHolderName").value.trim(),
        accountNumber: $("accountNumber").value.trim(),
        accountType: $("accountType").value,
        branchName: $("branchName").value.trim(),
        balance: $("balance").value,
        phoneNumber: $("phoneNumber").value.trim(),
        accountStatus: $("accountStatus").value
    };
}

// VALIDATION

function validate(data) {
    if (!data.accountHolderName) {
        throw new Error("Account holder name is required");
    }

    if (!data.accountNumber) {
        throw new Error("Account number is required");
    }

    if (!/^\d+$/.test(data.accountNumber)) {
        throw new Error("Account number must contain digits only");
    }

    if (data.balance.trim() === "" ||
        !Number.isFinite(Number(data.balance)) ||
        Number(data.balance) < 0) {
        throw new Error("Enter a valid account balance");
    }

    if (data.phoneNumber &&
        !/^\d{10}$/.test(data.phoneNumber)) {
        throw new Error("Phone number must contain 10 digits");
    }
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

function money(value) {
    return Number(value || 0).toLocaleString("en-IN", {
        style: "currency",
        currency: "INR",
        minimumFractionDigits: 2
    });
}

// DASHBOARD STATISTICS

function updateStats(data) {
    $("totalAccounts").textContent = data.length;

    $("activeAccounts").textContent =
        data.filter(a =>
            String(a.accountStatus).toUpperCase() === "ACTIVE"
        ).length;

    $("inactiveAccounts").textContent =
        data.filter(a =>
            String(a.accountStatus).toUpperCase() === "INACTIVE"
        ).length;

    const total = data.reduce(
        (sum, a) => sum + Number(a.balance || 0), 0
    );

    $("totalBalance").textContent = money(total);
}

// DISPLAY ACCOUNTS

function displayAccounts(data) {
    accounts = data;

    const tbody = $("accountData");
    tbody.innerHTML = "";

    if (!data || data.length === 0) {
        tbody.innerHTML = `
            <tr>
                <td colspan="8" class="empty">
                    No bank accounts found
                </td>
            </tr>
        `;
    }

    data.forEach(a => {
        const status = String(a.accountStatus || "").toUpperCase();

        const row = document.createElement("tr");

        row.innerHTML = `
            <td>#${safe(a.id)}</td>

            <td class="holder-name">
                ${safe(a.accountHolderName)}
            </td>

            <td class="account-number">
                ${safe(a.accountNumber)}
            </td>

            <td>${safe(a.accountType)}</td>

            <td>${safe(a.branchName)}</td>

            <td class="money">
                ${money(a.balance)}
            </td>

            <td>
                <span class="status ${safe(status)}">
                    ${safe(status)}
                </span>
            </td>

            <td>
                <button class="action-btn edit-btn"
                    data-action="edit" data-id="${safe(a.id)}">
                    Edit
                </button>

                <button class="action-btn deposit-btn"
                    data-action="deposit" data-id="${safe(a.id)}">
                    Deposit
                </button>

                <button class="action-btn withdraw-btn"
                    data-action="withdraw" data-id="${safe(a.id)}">
                    Withdraw
                </button>

                <button class="action-btn delete-btn"
                    data-action="delete" data-id="${safe(a.id)}">
                    Delete
                </button>
            </td>
        `;

        tbody.appendChild(row);
    });

    $("recordCount").textContent = data.length + " accounts";

    updateStats(data);
}

// GET ALL ACCOUNTS

async function getAccounts() {
    try {
        const data = await api(API);
        displayAccounts(data);
    } catch (error) {
        showMessage("Unable to load accounts: " + error.message, "error");

        $("accountData").innerHTML = `
            <tr>
                <td colspan="8" class="empty">
                    Backend connection failed. Check port 4040.
                </td>
            </tr>
        `;
    }
}

// POST - CREATE ACCOUNT

$("bankForm").addEventListener("submit", async event => {
    event.preventDefault();

    try {
        const data = getFormData();
        validate(data);

        data.balance = Number(data.balance);

        await api(API, "POST", data);

        showMessage("Bank account created successfully!");

        resetForm();
        await getAccounts();

    } catch (error) {
        showMessage(error.message, "error");
    }
});

// GET BY ID AND LOAD EDIT FORM

async function editAccount(id) {
    try {
        const a = await api(`${API}/${id}`);

        $("accountId").value = a.id;
        $("accountHolderName").value = a.accountHolderName ?? "";
        $("accountNumber").value = a.accountNumber ?? "";
        $("accountType").value = a.accountType ?? "";
        $("branchName").value = a.branchName ?? "";
        $("balance").value = a.balance ?? "";
        $("phoneNumber").value = a.phoneNumber ?? "";
        $("accountStatus").value = a.accountStatus ?? "ACTIVE";

        $("formTitle").textContent = "Update Bank Account";

        $("saveBtn").classList.add("hidden");
        $("updateBtn").classList.remove("hidden");

        $("accountForm").scrollIntoView({
            behavior: "smooth"
        });

    } catch (error) {
        showMessage(error.message, "error");
    }
}

// PUT - UPDATE ACCOUNT

$("updateBtn").addEventListener("click", async () => {
    try {
        const id = $("accountId").value;

        if (!id) {
            throw new Error("Select an account to update");
        }

        const data = getFormData();
        validate(data);

        data.balance = Number(data.balance);

        await api(`${API}/${id}`, "PUT", data);

        showMessage("Account updated successfully!");

        resetForm();
        await getAccounts();

    } catch (error) {
        showMessage(error.message, "error");
    }
});

// DELETE ACCOUNT

async function deleteAccount(id) {
    if (!confirm("Are you sure you want to delete this account?")) {
        return;
    }

    try {
        const result = await api(`${API}/${id}`, "DELETE");

        showMessage(
            typeof result === "string"
                ? result
                : "Account deleted successfully!"
        );

        await getAccounts();

    } catch (error) {
        showMessage(error.message, "error");
    }
}

// DEPOSIT MONEY

async function depositMoney(id) {
    const input = prompt("Enter deposit amount:");

    if (input === null) return;

    const amount = Number(input);

    if (input.trim() === "" ||
        !Number.isFinite(amount) || amount <= 0) {
        showMessage("Enter a valid deposit amount", "error");
        return;
    }

    try {
        await api(`${API}/${id}/deposit`, "PUT", {
            amount: amount
        });

        showMessage("Money deposited successfully!");

        await getAccounts();

    } catch (error) {
        showMessage(error.message, "error");
    }
}

// WITHDRAW MONEY

async function withdrawMoney(id) {
    const input = prompt("Enter withdrawal amount:");

    if (input === null) return;

    const amount = Number(input);

    if (input.trim() === "" ||
        !Number.isFinite(amount) || amount <= 0) {
        showMessage("Enter a valid withdrawal amount", "error");
        return;
    }

    try {
        await api(`${API}/${id}/withdraw`, "PUT", {
            amount: amount
        });

        showMessage("Money withdrawn successfully!");

        await getAccounts();

    } catch (error) {
        showMessage(error.message, "error");
    }
}

// TABLE BUTTON ACTIONS

$("accountData").addEventListener("click", event => {
    const button = event.target.closest("button[data-action]");

    if (!button) return;

    const id = button.dataset.id;
    const action = button.dataset.action;

    if (action === "edit") {
        editAccount(id);
    }

    if (action === "delete") {
        deleteAccount(id);
    }

    if (action === "deposit") {
        depositMoney(id);
    }

    if (action === "withdraw") {
        withdrawMoney(id);
    }
});

// SEARCH ACCOUNTS

$("searchBtn").addEventListener("click", async () => {
    try {
        const id = $("searchId").value.trim();
        const number = $("searchNumber").value.trim();
        const type = $("searchType").value;

        const count = [id, number, type].filter(Boolean).length;

        if (count > 1) {
            throw new Error("Use only one search field at a time");
        }

        let result;

        if (id) {
            result = await api(`${API}/${encodeURIComponent(id)}`);
            displayAccounts([result]);

        } else if (number) {
            result = await api(
                `${API}/number/${encodeURIComponent(number)}`
            );
            displayAccounts([result]);

        } else if (type) {
            result = await api(
                `${API}/type/${encodeURIComponent(type)}`
            );
            displayAccounts(result);

        } else {
            await getAccounts();
            return;
        }

        showMessage("Account search completed!");

    } catch (error) {
        displayAccounts([]);
        showMessage(error.message, "error");
    }
});

// CLEAR SEARCH

$("clearSearchBtn").addEventListener("click", () => {
    $("searchId").value = "";
    $("searchNumber").value = "";
    $("searchType").value = "";

    getAccounts();
});

// RESET FORM

function resetForm() {
    $("bankForm").reset();

    $("accountId").value = "";
    $("accountStatus").value = "ACTIVE";

    $("formTitle").textContent = "Create Bank Account";

    $("saveBtn").classList.remove("hidden");
    $("updateBtn").classList.add("hidden");
}

$("resetBtn").addEventListener("click", resetForm);

// REFRESH

$("refreshBtn").addEventListener("click", getAccounts);

// LOAD DATA WHEN PAGE OPENS

getAccounts();
