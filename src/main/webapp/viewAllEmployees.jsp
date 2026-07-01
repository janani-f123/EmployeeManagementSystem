<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.kce.employees.entity.Employee" %>
    <%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employees</title>
</head>
<body>
<%
List<Employee> employeeList = (List<Employee>)request.getAttribute("employeeList");
%>
<table border="1">
<tr>
<th>Employee ID</th>
<th>Employee Name</th>
<th>Department</th>
<th>Designation</th>
<th>Salary</th>
<th>Options</th>
</tr>
<% for(Employee employee: employeeList){ %>
<tr>
<td><%= employee.getEmpID() %></td>
<td><%= employee.getEmpName()%></td>
<td><%= employee.getDept()%></td>
<td><%= employee.getDesignation()%></td>
<td><%= employee.getSalary()%></td>
<td><form action="viewAll" method="post">
<input type="hidden" name="id" value="<%= employee.getEmpID()%>">
<button type="submit" name="option" value="edit">Edit</button>
<button type="submit" name="option" value="delete">Delete</button>
</form>
</tr>
<% } %>
</table>
</body>
</html>