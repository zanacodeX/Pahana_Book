<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="dto.Customer" %>
<!DOCTYPE html>
<html>
<meta charset="UTF-8">
    <title>Customer Dashboard</title>
</head>
<body>
    <h2>Welcome to your Dashboard!</h2>

    <%
        Customer customer = (Customer) request.getAttribute("customer");
        if (customer != null) {
    %>
        <p><strong>Name:</strong> <%= customer.getName() %></p>
        <p><strong>Address:</strong> <%= customer.getAddress() %></p>
        <p><strong>Phone:</strong> <%= customer.getPhone() %></p>
        <p><strong>Units Consumed:</strong> <%= customer.getUnitsConsumed() %></p>
    <%
        } else {
    %>
        <p>Customer data not found.</p>
    <%
        }
    %>

    <a href="LogoutServlet">Logout</a>
</body>
</html>