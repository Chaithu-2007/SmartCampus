
const API_ORIGIN = window.location.port === "1000"
    ? ""
    : `http://${window.location.hostname || "localhost"}:1000`;
const API_BASE_URL = `${API_ORIGIN}/api/campus`;
const BASE_URL = `${API_BASE_URL}/assets`;

let editingId = null;

const form = document.getElementById("assetForm");
const message = document.getElementById("message");
const table = document.getElementById("assetTable");

function showMessage(text, success) {
    message.textContent = text;
    message.style.color = success ? "green" : "red";
}

function getFormData() {
    const dept = document.getElementById("departmentId").value.trim();

    return {
        assetName: document.getElementById("assetName").value.trim(),
        assetCode: document.getElementById("assetCode").value.trim(),
        assetType: document.getElementById("assetType").value.trim(),
        departmentId: dept === "" ? null : Number(dept),
        location: document.getElementById("location").value.trim(),
        purchaseDate: document.getElementById("purchaseDate").value || null,
        assetStatus: document.getElementById("assetStatus").value
    };
}

// GET ALL
async function getAssets() {
    try {
        const response = await fetch(BASE_URL);

        if (!response.ok) {
            throw new Error("HTTP " + response.status);
        }

        const assets = await response.json();

        table.innerHTML = "";

        if (assets.length === 0) {
            table.innerHTML =
                '<tr><td colspan="9">No records found</td></tr>';
            return;
        }

        assets.forEach(asset => {
            const row = document.createElement("tr");

            const values = [
                asset.id,
                asset.assetName,
                asset.assetCode,
                asset.assetType,
                asset.department?.id ?? "",
                asset.location,
                asset.purchaseDate,
                asset.assetStatus
            ];

            values.forEach(value => {
                const td = document.createElement("td");
                td.textContent = value ?? "";
                row.appendChild(td);
            });

            const actions = document.createElement("td");

            const edit = document.createElement("button");
            edit.textContent = "Edit";
            edit.type = "button";
            edit.onclick = () => editAsset(asset);

            const del = document.createElement("button");
            del.textContent = "Delete";
            del.type = "button";
            del.onclick = () => deleteAsset(asset.id);

            actions.append(edit, del);
            row.appendChild(actions);
            table.appendChild(row);
        });

        showMessage("Records loaded successfully", true);

    } catch (error) {
        console.error(error);
        showMessage("GET failed: " + error.message, false);
    }
}

// POST AND PUT
form.addEventListener("submit", async function(event) {
    event.preventDefault();

    const asset = getFormData();

    try {
        const response = await fetch(
            editingId === null ? BASE_URL : `${BASE_URL}/${editingId}`,
            {
                method: editingId === null ? "POST" : "PUT",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(asset)
            }
        );

        if (!response.ok) {
            throw new Error(await response.text());
        }

        showMessage(
            editingId === null
                ? "Asset added successfully"
                : "Asset updated successfully",
            true
        );

        clearForm();
        await getAssets();

    } catch (error) {
        console.error(error);
        showMessage("Save failed: " + error.message, false);
    }
});

// EDIT
function editAsset(asset) {
    editingId = asset.id;

    document.getElementById("assetName").value = asset.assetName ?? "";
    document.getElementById("assetCode").value = asset.assetCode ?? "";
    document.getElementById("assetType").value = asset.assetType ?? "";

    document.getElementById("departmentId").value =
        asset.department?.id ?? "";

    document.getElementById("location").value = asset.location ?? "";
    document.getElementById("purchaseDate").value =
        asset.purchaseDate ?? "";

    document.getElementById("assetStatus").value =
        asset.assetStatus ?? "ACTIVE";

    document.getElementById("formTitle").textContent = "Update Asset";
    document.getElementById("saveBtn").textContent = "PUT - Update";

    showMessage("Editing asset ID: " + editingId, true);
}

// DELETE
async function deleteAsset(id) {

    if (!confirm("Are you sure you want to delete this asset?")) {
        return;
    }

    try {
        const response = await fetch(`${BASE_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        if (editingId === id) {
            clearForm();
        }

        showMessage("Asset deleted successfully", true);
        await getAssets();

    } catch (error) {
        console.error(error);
        showMessage("Delete failed: " + error.message, false);
    }
}

// SEARCH BY ASSET ID
async function searchAssetById() {

    const id = document.getElementById("searchAssetId").value.trim();

    if (!id) {
        showMessage("Enter Asset ID", false);
        return;
    }

    try {
        const response = await fetch(`${BASE_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Asset not found");
        }

        const asset = await response.json();

        table.innerHTML = "";

        const row = document.createElement("tr");

        const values = [
            asset.id,
            asset.assetName,
            asset.assetCode,
            asset.assetType,
            asset.department?.id ?? "",
            asset.location,
            asset.purchaseDate,
            asset.assetStatus
        ];

        values.forEach(value => {
            const td = document.createElement("td");
            td.textContent = value ?? "";
            row.appendChild(td);
        });

        const actions = document.createElement("td");

        const edit = document.createElement("button");
        edit.textContent = "Edit";
        edit.onclick = () => editAsset(asset);

        const del = document.createElement("button");
        del.textContent = "Delete";
        del.onclick = () => deleteAsset(asset.id);

        actions.append(edit, del);
        row.appendChild(actions);
        table.appendChild(row);

        showMessage("Asset found successfully", true);

    } catch (error) {
        showMessage(error.message, false);
    }
}

// SEARCH BY DEPARTMENT ID
async function searchByDepartment() {

    const id = document.getElementById("searchDepartmentId").value.trim();

    if (!id) {
        showMessage("Enter Department ID", false);
        return;
    }

    try {
        const response = await fetch(
            `${BASE_URL}/department/${id}`
        );

        if (!response.ok) {
            throw new Error("Department not found");
        }

        const assets = await response.json();

        table.innerHTML = "";

        if (assets.length === 0) {
            table.innerHTML =
                '<tr><td colspan="9">No assets in this department</td></tr>';
            return;
        }

        assets.forEach(asset => {
            const row = document.createElement("tr");

            const values = [
                asset.id,
                asset.assetName,
                asset.assetCode,
                asset.assetType,
                asset.department?.id ?? "",
                asset.location,
                asset.purchaseDate,
                asset.assetStatus
            ];

            values.forEach(value => {
                const td = document.createElement("td");
                td.textContent = value ?? "";
                row.appendChild(td);
            });

            const actions = document.createElement("td");

            const edit = document.createElement("button");
            edit.textContent = "Edit";
            edit.onclick = () => editAsset(asset);

            const del = document.createElement("button");
            del.textContent = "Delete";
            del.onclick = () => deleteAsset(asset.id);

            actions.append(edit, del);
            row.appendChild(actions);
            table.appendChild(row);
        });

        showMessage("Department assets loaded", true);

    } catch (error) {
        showMessage(error.message, false);
    }
}

// DEPARTMENT DETAILS
async function getDepartmentDetails() {

    const id = document.getElementById("searchDepartmentId").value.trim();

    if (!id) {
        showMessage("Enter Department ID", false);
        return;
    }

    try {
        const response = await fetch(
            `${API_BASE_URL}/departments/${id}`
        );

        if (!response.ok) {
            throw new Error("Department not found");
        }

        const dept = await response.json();

        document.getElementById("departmentDetails").textContent =
            "Department: " + dept.departmentName +
            " | Building: " + dept.building +
            " | Floor: " + dept.floor;

        showMessage("Department details loaded", true);

    } catch (error) {
        showMessage(error.message, false);
    }
}

// CLEAR
function clearForm() {

    form.reset();
    editingId = null;

    document.getElementById("formTitle").textContent = "Add New Record";
    document.getElementById("saveBtn").textContent = "POST - Save";

    showMessage("Form cleared", true);
}

document.getElementById("clearBtn")
    .addEventListener("click", clearForm);

document.getElementById("refreshBtn")
    ?.addEventListener("click", getAssets);

getAssets();
