let selectedAssets = [];
let tempAssetName = "";

function changeQuantity(button, change) {
    const input = button.parentNode.querySelector('.quantity-input');
    let currentValue = parseInt(input.value) || 0;
    currentValue += change;
    if (currentValue < 0) currentValue = 0;
    input.value = currentValue;
}

function addToTable(assetName, availableQuantity, button) {
    const quantityInput = button.closest(".card-body").querySelector(".quantity-input");
    const quantity = parseInt(quantityInput.value) || 0;

    if (quantity <= 0) {
        alert("Please enter a valid quantity.");
        return;
    }

    // Check if already exists in the selectedAssets array
    const existingAsset = selectedAssets.find(a => a.assetName === assetName);
    
    let availText = String(availableQuantity || 0);
    let assetText = String(assetName || "this item");


    if (existingAsset) {
        const newTotal = existingAsset.quantity + quantity;

        if (newTotal > availableQuantity) {
        	quantityInput.value = "0";
        	alert("You can only borrow " + availText + " for " + assetText + ".");
        	return;
        }

        existingAsset.quantity = newTotal;
    } else {
        if (quantity > availableQuantity) {
        	quantityInput.value = "0";
        	alert("Only " + availText + " available for " + assetText + ".");
        	return;
        }
		
        selectedAssets.push({ assetName, quantity, availableQuantity });
    }
    
    quantityInput.value = "0";
    updateTable();

}


function updateTable() {
	    const tableBody = document.querySelector("#selectedTable tbody");
	    console.log("Found table body:", tableBody);

	    tableBody.innerHTML = ""; // clear old rows

	    if (selectedAssets.length === 0) {
	        const emptyRow = document.createElement("tr");
	        emptyRow.id = "emptyRow";
	        emptyRow.innerHTML = `<td colspan="3" class="text-muted">No assets added yet</td>`;
	        tableBody.appendChild(emptyRow);
	        console.log("Table cleared - no assets.");
	    } else {
	        selectedAssets.forEach((asset, index) => {
	            console.log("Adding row:", asset);

	            const row = document.createElement("tr");

	            // Use textContent instead of innerHTML to ensure the values show up safely
	            const nameCell = document.createElement("td");
	            nameCell.textContent = asset.assetName;

	            const qtyCell = document.createElement("td");
	            qtyCell.textContent = asset.quantity;

	            const btnCell = document.createElement("td");
	            const removeBtn = document.createElement("button");
	            removeBtn.type = "button";
	            removeBtn.className = "btn btn-sm btn-outline-danger py-0 px-2";
	            removeBtn.textContent = "×";
	            removeBtn.onclick = () => removeAsset(index);

	            btnCell.appendChild(removeBtn);

	            row.appendChild(nameCell);
	            row.appendChild(qtyCell);
	            row.appendChild(btnCell);

	            tableBody.appendChild(row);
	        });
	    }

	    updateTotalQuantity();

}


function removeAsset(index) {
    selectedAssets.splice(index, 1);
    updateTable();
}

function updateTotalQuantity() {
    const total = selectedAssets.reduce((sum, a) => sum + a.quantity, 0);
    document.getElementById("totalQty").textContent = total;
}

document.querySelector("#assetForm").addEventListener("submit", function(e) {
    if (selectedAssets.length === 0) {
        e.preventDefault();
        alert("No assets selected!");
        return;
    }

    const assetNames = selectedAssets.map(a => a.assetName);
    const quantities = selectedAssets.map(a => a.quantity);

    this.assetNames.value = assetNames.join(",");
    this.quantities.value = quantities.join(",");
});
