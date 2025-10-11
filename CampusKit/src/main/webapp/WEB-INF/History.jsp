<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Returned Items History</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8f9fa;
        }
        h2 {
            text-align: center;
            margin-top: 40px;
        }
        table {
            margin: 40px auto;
            border-collapse: collapse;
            width: 90%;
            background: white;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }
        th, td {
            padding: 12px 15px;
            border: 1px solid #ddd;
            text-align: center;
        }
        th {
            background-color: #212529;
            color: white;
        }
        tr:nth-child(even) {
            background-color: #f2f2f2;
        }
        .btn-detail {
            background-color: #007bff;
            color: white;
            padding: 6px 12px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            text-decoration: none;
        }
        .btn-detail:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>

<h2>Returned Items History</h2>

<table>
    <thead>
        <tr>
            <th>Name</th>
            <th>Returned Date</th>
            <th>Asset</th>
            <th>Quantity</th>
            <th>Details</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="h" items="${historyList}">
            <tr>
                <td>${h.name}</td>
                <td>${h.returned_date}</td>
                <td>${h.assets}</td>
                <td>${h.quantity}</td>
                <td>
                    <a href="/history/details/${h.id}" class="btn-detail">View</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>
