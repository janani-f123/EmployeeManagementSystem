<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.kce.employees.entity.Employee" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit</title>
</head>
<body>
<% Employee employee= (Employee) request.getAttribute("employee"); %>
<form action="edit" method="post">
<input type="hidden" name="id" value="<%= employee.getEmpID() %>">
<p>Name: <input type="text" name="empName" value="<%= employee.getEmpName()%>"></p>
<p>Department: <input type="text" name="dept" value="<%= employee.getDept()%>"></p>
<p>Designation: <input type="text" name="designation" value="<%= employee.getDesignation()%>"></p>
<p>Salary: <input type="number" name="salary" value="<%= employee.getSalary()%>"></p>
<button type="submit">Edit</button>
</form>
</body>
</html>