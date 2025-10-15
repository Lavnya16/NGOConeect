<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.sql.*" %>
<%@ page import="servlet.*" %>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>View NGOs | NGO Connect</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background-color: #f5f7fa;
        margin: 0;
        padding: 20px;
    }
    .container {
        max-width: 1200px;
        margin: 0 auto;
        background: white;
        padding: 30px;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
    }
    h1 {
        color: #2c3e50;
        text-align: center;
        margin-bottom: 30px;
        padding-bottom: 15px;
        border-bottom: 2px solid #eee;
    }
    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 20px;
    }
    th {
        background-color: #3498db;
        color: white;
        padding: 12px;
        text-align: left;
    }
    td {
        padding: 10px 12px;
        border-bottom: 1px solid #eee;
    }
    tr:nth-child(even) {
        background-color: #f8f9fa;
    }
    tr:hover {
        background-color: #f1f7fd;
    }
    .action-btns {
        display: flex;
        gap: 10px;
    }
    .btn {
        padding: 6px 12px;
        border: none;
        border-radius: 4px;
        cursor: pointer;
        font-size: 14px;
    }
    .edit-btn {
        background-color: #f39c12;
        color: white;
    }
    .delete-btn {
        background-color: #e74c3c;
        color: white;
    }
</style>
</head>
<body>
<div class="container">
<h1>View NGOs</h1>
<% 
Connection con = DbConnection.connect();
PreparedStatement pstmt = con.prepareStatement("select * from ngo");
ResultSet rs = pstmt.executeQuery();
%>

<table>
<thead>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Focus Area</th>
        <th>Contact</th>
        <th>Email</th>
        <th>Actions</th>
    </tr>
</thead>
<tbody>
<% while(rs.next()){ %>
    <tr>
        <td><%= rs.getInt(1) %></td>
        <td><%= rs.getString(2) %></td>
        <td><%= rs.getString(3) %></td>
        <td><%= rs.getString(4) %></td>
        <td><%= rs.getString(5) %></td>
        <td class="action-btns">
            <button class="btn edit-btn">Edit</button>
            <button class="btn delete-btn">Delete</button>
        </td>
    </tr>
<% } %>    
</tbody>
</table>
</div>
</body>
</html>