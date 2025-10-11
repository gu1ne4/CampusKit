<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Assets</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<style>
.asset-img {
    width: 80px;
    height: 80px;
    object-fit: cover;
    border-radius: 10px;
}

</style>
<body>
<div class="container py-5">
    <h2 class="text-center mb-4">All Assets</h2>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2 class="text-center mb-0">All Assets</h2>
    <a href="/add-asset" class="btn btn-success">+ Add Asset</a>
</div>


    <table class="table table-bordered table-striped text-center">
        <thead class="table-dark">
            <tr>
                <th>Image</th>
                <th>Name</th>
                <th>Quantity</th>
                <th>Category</th>
                <th></th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="asset" items="${assets}" >
                <tr>
 					<td><img src="${asset.asset_imglink}" class="asset-img"/></td>
                    <td><c:out value="${asset.asset_name}" /></td>
                    <td><c:out value="${asset.asset_quantity}" /></td>
                    <td><c:out value="${asset.asset_category}" /></td>
                    <td>
					    <a href="/edit-asset/${asset.id}" class="btn btn-warning btn-sm">
					        Edit
					    </a>
					    <form action="/delete-asset/${asset.id}" method="post" style="display:inline;">
					        <button type="submit" class="btn btn-danger btn-sm"
					                onclick="return confirm('Are you sure you want to delete this asset?');">
					            Delete
					        </button>
					    </form>
					</td>
       
                </tr>
            </c:forEach>
            <c:if test="${empty assets}">
                <tr>
                    <td colspan="5" class="text-muted">No assets found</td>
                </tr>
            </c:if>
        </tbody>
    </table>
</div>
</body>
</html>
