<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>History Details</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8f9fa;
        }
        h2 {
            text-align: center;
            margin-top: 40px;
            font-weight: bold;
        }
        table {
            margin: 40px auto;
            border-collapse: collapse;
            width: 70%;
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
        .btn-back {
            display: block;
            width: fit-content;
            margin: 20px auto;
            background-color: #007bff;
            color: white;
            padding: 8px 16px;
            border-radius: 5px;
            text-decoration: none;
        }
        .btn-back:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>

<h2>History Details</h2>

<table>
    <thead>
        <tr>
            <th>Date Borrowed</th>
            <th>Return Date</th>
            <th>Penalties</th>
            <th>Reason</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td>${detail.date_borrowed}</td>
            <td>${detail.return_date}</td>
            <td>${detail.penalties}</td>
            <td>${detail.reason}</td>
        </tr>
    </tbody>
</table>

<a href="/History" class="btn-back">← Back to History List</a>

</body>
</html>
