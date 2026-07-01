package com.kce.employees.servlets;
import java.io.IOException;
import java.io.PrintWriter;

import com.kce.employees.entity.Employee;
import com.kce.employees.service.Administrator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/add")
public class AddServlet extends HttpServlet {

	Administrator admin;
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Employee employee = new Employee();
		employee.setEmpName(request.getParameter("empName"));
		employee.setDept(request.getParameter("dept"));
		employee.setDesignation(request.getParameter("designation"));
		employee.setSalary(Double.valueOf(request.getParameter("salary")));
		admin = new Administrator();
		admin.addEmployee(employee);
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.print("<html><body><h1>Employee added successfully</h1></body></html>");
    }

}
