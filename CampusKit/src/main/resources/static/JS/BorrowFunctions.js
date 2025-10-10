// Handle "Open Form" button clicks
document.querySelectorAll('.open-form-btn').forEach(button => {
    button.addEventListener('click', e => {
        const row = e.target.closest('tr');
        const cells = row.querySelectorAll('td');

        // Extract row data
        const name = cells[0].innerText;
        const id = cells[1].innerText;
        const reason = cells[2].innerText;
        const returnDate = cells[3].innerText;
        const asset = cells[4].innerText;
        const qty = parseInt(cells[5].innerText);
        const status = cells[6].innerText;

        // Fill card details
        document.getElementById('cardName').textContent = name;
        document.getElementById('cardID').textContent = id;
        document.getElementById('cardReason').textContent = reason;
        document.getElementById('cardReturn').textContent = returnDate;
        document.getElementById('cardAsset').textContent = asset;
        document.getElementById('cardQty').textContent = qty;
        document.getElementById('cardStatus').textContent = status;

        // Overdue checkbox handling
        const overdueCheckbox = document.getElementById('penaltyOverdue');
        if (status.toLowerCase().includes('overdue')) {
            overdueCheckbox.checked = true;
            overdueCheckbox.disabled = true; // 🔒 make it read-only
        } else {
            overdueCheckbox.checked = false;
            overdueCheckbox.disabled = false;
        }

        // ✅ Set hidden form values
        document.getElementById('formFullName').value = name;
        document.getElementById('formAssetName').value = asset;

        // ✅ Set max allowed quantity in input
        const returnInput = document.getElementById('returnQuantity');
        returnInput.max = qty; // 🔒 prevent input higher than borrowed
        returnInput.value = ""; // clear old value

        // ✅ Optional: Show helper text dynamically
        returnInput.addEventListener('input', () => {
            if (parseInt(returnInput.value) > qty) {
                returnInput.setCustomValidity(`You only borrowed ${qty} item(s).`);
            } else {
                returnInput.setCustomValidity("");
            }
        });

        // Show both cards
        document.getElementById('infoCard').classList.remove('hidden');
        document.getElementById('returnCard').classList.remove('hidden');
    });
});

// ✅ Let the form submit normally (no preventDefault)


// Handle form submission (for now, just alert the result)
document.getElementById('returnForm').addEventListener('submit', e => {

    const penalties = Array.from(document.querySelectorAll('input[name="penalties"]:checked'))
                           .map(cb => cb.value);
    const quantity = document.getElementById('returnQuantity').value;

    alert(`Return submitted!\n\nPenalties: ${penalties.join(', ') || 'None'}\nQuantity Returned: ${quantity}`);
});