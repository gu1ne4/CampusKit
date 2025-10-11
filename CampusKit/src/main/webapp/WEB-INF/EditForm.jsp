<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Asset</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-5">
    <h2 class="text-center mb-4">Edit Asset</h2>

    <form action="/update-asset" method="post" class="card p-4 shadow-sm">

        <input type="hidden" name="asset_id" value="${asset.id}">

        <div class="mb-3">
            <label class="form-label fw-bold">Asset Name</label>
            <input type="text" name="asset_name" class="form-control" value="${asset.asset_name}" required>
        </div>

        <div class="mb-3">
            <label class="form-label fw-bold">Quantity</label>
            <input type="number" name="asset_quantity" class="form-control" value="${asset.asset_quantity}" min="0" required>
        </div>

        <div class="mb-3">
            <label class="form-label fw-bold">Category</label>
            <input type="text" name="asset_category" class="form-control" value="${asset.asset_category}" required>
        </div>

        <div class="mb-3">
            <label class="form-label fw-bold">Image Link</label>
            <input type="text" name="asset_imglink" class="form-control" value="${asset.asset_imglink}">
        </div>
        
        <input type="hidden" name="id" value="${asset.id}" />
        

        <div class="text-center">
            <button type="submit" class="btn btn-success px-4">Save Changes</button>
            <a href="/assets" class="btn btn-secondary px-4">Cancel</a>
        </div>
    </form>
    
    <c:if test="${not empty errorMessage}">
    <div class="alert alert-danger text-center">${errorMessage}</div>
	</c:if>
	
</div>
</body>
</html>
