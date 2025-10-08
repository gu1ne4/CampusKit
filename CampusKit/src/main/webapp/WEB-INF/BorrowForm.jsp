<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Borrow Asset Form | CampusKit</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container py-5">
    <div class="card shadow-sm border-0 mx-auto" style="max-width: 600px;">
        <div class="card-body p-4">
            <h3 class="text-center text-primary mb-4">Borrow Asset Form</h3>

            <form action="submitBorrowRequest" method="post" id="borrowForm">
                
                <!-- 🧍 Student Name -->
                <div class="mb-3">
                    <label for="studentName" class="form-label fw-semibold">Student Name</label>
                    <input type="text" class="form-control" id="studentName" name="studentName" required placeholder="Enter your full name">
                </div>

                <!-- 🆔 Student ID -->
                <div class="mb-3">
                    <label for="studentID" class="form-label fw-semibold">Student ID</label>
                    <input type="text" class="form-control" id="studentID" name="studentID" required placeholder="e.g. 2025-00000">
                </div>

                <!-- 📝 Reason for Borrowing -->
                <div class="mb-3">
                    <label for="reason" class="form-label fw-semibold">Reason for Borrowing</label>
                    <textarea class="form-control" id="reason" name="reason" rows="3" required placeholder="State your reason for borrowing the asset"></textarea>
                </div>

                <!-- 📅 Return Date -->
                <div class="mb-3">
                    <label for="returnDate" class="form-label fw-semibold">Return Date</label>
                    <input type="date" class="form-control" id="returnDate" name="returnDate" required>
                </div>

                <!-- Hidden inputs (if coming from asset page) -->
                <input type="hidden" name="assetNames" value="${param.assetNames}">
                <input type="hidden" name="quantities" value="${param.quantities}">

                <button type="submit" class="btn btn-primary w-100 mt-3">Submit Borrow Request</button>
            </form>
        </div>
    </div>
</div>

<script>
document.getElementById("borrowForm").addEventListener("submit", function(e) {
    const studentName = this.studentName.value.trim();
    const studentID = this.studentID.value.trim();
    const reason = this.reason.value.trim();
    const returnDate = this.returnDate.value;

    if (!studentName || !studentID || !reason || !returnDate) {
        e.preventDefault();
        alert("Please fill out all required fields.");
    }
});
</script>

</body>
</html>
