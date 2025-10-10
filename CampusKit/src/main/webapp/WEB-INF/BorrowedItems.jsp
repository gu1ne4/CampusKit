<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Borrowed Items</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    .info-card {
        position: sticky;
        top: 2rem;
    }
    .hidden {
        display: none;
    }
</style>
</head>
<body class="bg-light">
<div class="container py-5">
    <h2 class="text-center mb-4">All Borrowed Items</h2>

    <div class="row">
        <!-- TABLE -->
        <div class="col-md-8">
            <table id="borrowTable" class="table table-bordered table-striped text-center align-middle">
                <thead class="table-dark">
                    <tr>
                        <th>Full Name</th>
                        <th>Student/Employee ID</th>
                        <th>Reason</th>
                        <th>Return Date</th>
                        <th>Asset Names</th>
                        <th>Quantities</th>
                        <th>Status</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="borrow" items="${borrowedList}">
                        <tr>
                            <td><c:out value="${borrow.user_name}" /></td>
                            <td><c:out value="${borrow.user_ID}" /></td>
                            <td><c:out value="${borrow.reason}" /></td>
                            <td><c:out value="${borrow.return_date}" /></td>
                            <td><c:out value="${borrow.asset_name}" /></td>
                            <td><c:out value="${borrow.asset_quantity}" /></td>
                            <td><c:out value="${borrow.status}" /></td>
                            <td>
                                <button class="btn btn-primary btn-sm open-form-btn">Open Form</button>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty borrowedList}">
                        <tr>
                            <td colspan="8" class="text-muted">No borrowed items yet</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>

        <!-- RIGHT SIDE CARDS -->
        <div class="col-md-4">
            <!-- BORROW DETAILS CARD -->
            <div id="infoCard" class="card shadow info-card" >
                <div class="card-header bg-primary text-white">
                    Borrow Details
                </div>
                <div class="card-body">
                    <p><strong>Full Name:</strong> <span id="cardName"></span></p>
                    <p><strong>ID:</strong> <span id="cardID"></span></p>
                    <p><strong>Reason:</strong> <span id="cardReason"></span></p>
                    <p><strong>Return Date:</strong> <span id="cardReturn"></span></p>
                    <p><strong>Asset:</strong> <span id="cardAsset"></span></p>
                    <p><strong>Quantity:</strong> <span id="cardQty"></span></p>
                    <p><strong>Status:</strong> <span id="cardStatus"></span></p>
                </div>
            </div>

            <!-- RETURN FORM CARD -->
            <div id="returnCard" class="card shadow mt-4" >
                <div class="card-header bg-success text-white">
                    Return Form
                </div>
                <div class="card-body">
                    <form id="returnForm" method="post" action="/return-item">
                        <div class="mb-3">
                            <label class="form-label fw-bold">Penalties</label><br>
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="penaltyDamaged" name="penalties" value="Damaged Item">
                                <label class="form-check-label" for="penaltyDamaged">Damaged Item</label>
                            </div>
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="penaltyOverdue" name="penalties" value="Overdue Return">
                                <label class="form-check-label" for="penaltyOverdue">Overdue Return</label>
                            </div>
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="penaltyLost" name="penalties" value="Lost Item">
                                <label class="form-check-label" for="penaltyLost">Lost Item</label>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label for="returnQuantity" class="form-label fw-bold">Quantity Returned</label>
                            <input type="number" min="1" class="form-control" id="returnQuantity" name="returnQuantity" required>
                        </div>
                        
                        <input type="hidden" id="formFullName" name="fullName">
    					<input type="hidden" id="formAssetName" name="assetName">

                        <div class="d-grid">
                            <button type="submit" class="btn btn-success">Submit Return</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<script type="text/javascript" src="/JS/BorrowFunctions.js"></script>

</body>
</html>
