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
        const qty = cells[5].innerText;
        const status = cells[6].innerText;

        // Fill card details
        document.getElementById('cardName').textContent = name;
        document.getElementById('cardID').textContent = id;
        document.getElementById('cardReason').textContent = reason;
        document.getElementById('cardReturn').textContent = returnDate;
        document.getElementById('cardAsset').textContent = asset;
        document.getElementById('cardQty').textContent = qty;
        document.getElementById('cardStatus').textContent = status;

        // Show both cards
        document.getElementById('infoCard').classList.remove('hidden');
        document.getElementById('returnCard').classList.remove('hidden');
    });
});

// Handle form submission (for now, just alert the result)
document.getElementById('returnForm').addEventListener('submit', e => {
    e.preventDefault();

    const penalties = Array.from(document.querySelectorAll('input[name="penalties"]:checked'))
                           .map(cb => cb.value);
    const quantity = document.getElementById('returnQuantity').value;

    alert(`Return submitted!\n\nPenalties: ${penalties.join(', ') || 'None'}\nQuantity Returned: ${quantity}`);
});