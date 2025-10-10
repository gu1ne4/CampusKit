<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Asset</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-5">
    <h2 class="mb-4 text-center">Add New Asset</h2>

    <form action="/save-asset" method="post" class="card p-4 shadow-sm">
        <div class="mb-3">
            <label class="form-label">Name</label>
            <input type="text" class="form-control" name="asset_name" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Quantity</label>
            <input type="number" class="form-control" name="asset_quantity" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Image Link</label>
            <input type="text" class="form-control" name="asset_imglink" required>
        </div>

        <div class="mb-3">
	    <label class="form-label fw-bold">Category</label>
	    <select name="asset_category" class="form-select" required>
	        <option value="" disabled ${empty asset.asset_category ? 'selected' : ''}>-- Select Category --</option>
	        <option value="Electronics" ${asset.asset_category == 'Electronics' ? 'selected' : ''}>Electronics</option>
	        <option value="Furniture" ${asset.asset_category == 'Furniture' ? 'selected' : ''}>Furniture</option>
	        <option value="Miscellaneous" ${asset.asset_category == 'Miscellaneous' ? 'selected' : ''}>Miscellaneous</option>
	    </select>
		</div>


        <div class="text-center">
            <button type="submit" class="btn btn-success px-4">Add Asset</button>
            <a href="/assets" class="btn btn-secondary px-4">Cancel</a>
        </div>
    </form>
    
    <c:if test="${not empty errorMessage}">
    <div class="alert alert-danger text-center">${errorMessage}</div>
	</c:if>
    	
</div>
</body>
</html>
