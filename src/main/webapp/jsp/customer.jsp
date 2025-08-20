<%--
  Created by IntelliJ IDEA.
  User: Chalana PC
  Date: 8/16/2025
  Time: 6:25 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Pahana Edu - Manage Customers</title>
    <!-- Bootstrap CSS CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .container {
            max-width: 900px;
            margin: 50px auto;
            padding: 20px;
            background-color: #fff;
            border-radius: 8px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
        }
        .navbar-brand img {
            max-height: 40px;
        }
        .table-responsive {
            margin-top: 20px;
        }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-light bg-light">
    <div class="container-fluid">
        <a class="navbar-brand" href="<%=request.getContextPath()%>/dashboard">
            <img src="<%=request.getContextPath()%>/assets/images/logo.png" alt="Pahana Edu Logo">
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link active" href="<%=request.getContextPath()%>/dashboard">Dashboard</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link active" href="<%=request.getContextPath()%>/customer">Manage Customers</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="<%=request.getContextPath()%>/item">Manage Items</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="<%=request.getContextPath()%>/help">Help</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="<%=request.getContextPath()%>/logout" onclick="return confirm('Are you sure you want to logout?')">Logout</a>
                </li>
            </ul>
        </div>
    </div>
</nav>


<div class="container">
    <h1 class="text-center mb-4">Manage Customers</h1>
    <!-- Customer Form (Add or Edit) -->
    <h3>${not empty customerToEdit ? 'Edit Customer' : 'Add New Customer'}</h3>
    <form action="<%=request.getContextPath()%>/customer" method="post" class="mb-4">
        <input type="hidden" name="action" value="${not empty customerToEdit ? 'update' : 'add'}">
        <div class="row">
            <div class="col-md-6 mb-3">
                <label for="accountNumber" class="form-label">Account Number</label>
                <input type="text" class="form-control" id="accountNumber" name="accountNumber" value="${customerToEdit.accountNumber}" ${not empty customerToEdit ? 'readonly' : ''} required>
            </div>
            <div class="col-md-6 mb-3">
                <label for="name" class="form-label">Name</label>
                <input type="text" class="form-control" id="name" name="name" value="${customerToEdit.name}" required>
            </div>
            <div class="col-md-6 mb-3">
                <label for="address" class="form-label">Address</label>
                <input type="text" class="form-control" id="address" name="address" value="${customerToEdit.address}" required>
            </div>
            <div class="col-md-6 mb-3">
                <label for="telephone" class="form-label">Telephone</label>
                <input type="text" class="form-control" id="telephone" name="telephone" value="${-customerToEdit.telephone}" required>
            </div>
            <div class="col-md-6 mb-3">
                <label for="unitsConsumed" class="form-label">Units Consumed</label>
                <input type="number" class="form-control" id="unitsConsumed" name="unitsConsumed" value="${customerToEdit.unitsConsumed}" required>
            </div>
        </div>
        <button type="submit" class="btn btn-primary">${not empty customerToEdit ? 'Update Customer' : 'Add Customer'}</button>
    </form>

    <h3>Customer List</h3>
    <table class="table table-bordered">
        <thead>
        <tr>
            <th>Account Number</th>
            <th>Name</th>
            <th>Address</th>
            <th>Telephone</th>
            <th>Units Consumed</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="customer" items="${customerList}">
            <tr>
                <td>${customer.accountNumber}</td>
                <td>${customer.name}</td>
                <td>${customer.address}</td>
                <td>${customer.telephone}</td>
                <td>${customer.unitsConsumed}</td>
                <td>
                    <a href="<%=request.getContextPath()%>/customer?action=edit&accountNumber=${customer.accountNumber}" class="btn btn-sm btn-warning">Edit</a>
                    <a href="<%=request.getContextPath()%>/customer?action=delete&accountNumber=${customer.accountNumber}" class="btn btn-sm btn-danger" onclick="return confirm('Are you sure?')">Delete</a>
                    <a href="<%=request.getContextPath()%>/customer?action=bill&accountNumber=${customer.accountNumber}" class="btn btn-sm btn-info">View Bill</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>


<!-- Bootstrap JS CDN -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
</body>
</html>