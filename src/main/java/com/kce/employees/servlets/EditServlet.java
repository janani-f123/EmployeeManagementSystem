package com.kce.employees.servlets;
import java.io.IOException;
import java.io.PrintWriter;

import com.kce.employees.entity.Employee;
import com.kce.employees.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/edit")
public class EditServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Administrator admin = new Administrator();
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Employee employee = new Employee();
		employee.setEmpName(request.getParameter("empName"));
		employee.setDept(request.getParameter("dept"));
		employee.setDesignation(request.getParameter("designation"));
		employee.setSalary(Double.valueOf(request.getParameter("salary")));
		int id = Integer.valueOf(request.getParameter("id"));
		admin.updateEmployee(employee, id);
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.print("<html><body><h1>Employee updated successfully</h1></body></html>");
	}

}
