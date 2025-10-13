<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>CampusKit Assets</title>
+

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="/CSS/BorrowStyle.css" rel="stylesheet">

</head>

<body class="bg-light">
<div class="container py-5">
<h2 class="text-center mb-4">CampusKit Assets</h2>

<div class="d-flex justify-content-between align-items-center mb-3">
  <h5 class="text-primary mb-0">Filter by Category:</h5>
  <select id="categoryFilter" class="form-select form-select-sm w-auto">
    <option value="All">All Items</option>
    <option value="Electronics">Electronics</option>
    <option value="Furniture">Furniture</option>
    <option value="Miscellaneous">Miscellaneous</option>
  </select>
</div>


<div class="row">
    
<div class="col-md-8">
<div class="row g-4">
<c:forEach var="asset" items="${assets}">
  <div class="col-md-4 mb-3 asset-card" data-category="${asset.asset_category}">
    <div class="card shadow-sm border-0 h-100 
         ${asset.asset_quantity == 0 ? 'unavailable' : ''}">
      
      <img src="${asset.asset_imglink}" class="card-img-top" alt="${asset.asset_name}" style="height: 160px; object-fit: cover;"/>

      <div class="card-body text-center">
        <h5 class="card-title text-primary">${asset.asset_name}</h5>

        <div class="d-flex justify-content-center align-items-center my-2">
          <button class="btn btn-outline-secondary btn-sm" onclick="changeQuantity(this, -1)">−</button>
          <input type="text" class="form-control text-center mx-2 quantity-input" value="0" style="width: 60px;" readonly>
          <button class="btn btn-outline-secondary btn-sm" onclick="changeQuantity(this, 1)">+</button>
        </div>

        <button type="button" class="btn btn-outline-success btn-sm w-100"
          onclick="addToTable('<c:out value="${asset.asset_name}" />', ${asset.asset_quantity}, this)"
          ${asset.asset_quantity == 0 ? 'disabled' : ''}>
          Add
        </button>
      </div>
    </div>
  </div>
</c:forEach>

            </div>
        </div>


<div class="col-md-4">
  <div class="card shadow-sm border-0">
    <div class="card-body">
      <h5 class="card-title text-center text-primary mb-3">Selected Assets</h5>

      <table class="table table-sm table-bordered text-center align-middle" id="selectedTable">
        <thead class="table-light">
          <tr>
            <th>Asset</th>
            <th>Qty</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          <tr id="emptyRow">
            <td colspan="3" class="text-muted">No assets added yet</td>
          </tr>
        </tbody>
      </table>

      <div class="d-flex justify-content-between align-items-center mt-2">
        <span class="fw-semibold">Total Items:</span>
        <span id="totalQty" class="fw-bold text-primary">0</span>
      </div>


      <hr>
      <form id="assetForm" action="/submit-assets" method="post">
        <h6 class="text-primary mb-2 text-center">Borrower Information</h6>

        <div class="mb-2">
          <label class="form-label small">Full Name</label>
          <input type="text" class="form-control form-control-sm" name="fullName" required>
        </div>

        <div class="mb-2">
          <label class="form-label small">Student ID / Employee ID</label>
          <input type="text" class="form-control form-control-sm" name="seID" required>
        </div>

        <div class="mb-2">
          <label class="form-label small">Reason for Borrowing</label>
          <textarea class="form-control form-control-sm" name="reason" rows="2" required></textarea>
        </div>

        <div class="mb-3">
          <label class="form-label small">Return Date</label>
          <input type="date" id="returnDate" name="returnDate" class="form-control" required min="">

        </div>

        <input type="hidden" name="assetNames">
        <input type="hidden" name="quantities">

        <button type="submit" class="btn btn-primary w-100 mt-2">
          Submit Borrow Request
        </button>
      </form>
    </div>
  </div>
</div>

    </div>
</div>

<script>
document.addEventListener("DOMContentLoaded", function() {
    const today = new Date();
    // Adjust to local timezone by removing the timezone offset
    const localDate = new Date(today.getTime() - today.getTimezoneOffset() * 60000)
        .toISOString()
        .split("T")[0];
    document.getElementById("returnDate").setAttribute("min", localDate);
});
</script>


<script type="text/javascript" src="/JS/HomeFunctions.js"></script>

</body>
</html>
