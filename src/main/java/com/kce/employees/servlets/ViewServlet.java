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
@WebServlet("/view")
public class ViewServlet extends HttpServlet {
	Administrator admin = new Administrator();
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.valueOf(request.getParameter("empId"));
		Employee employee = admin.fetchEmployee(id);
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.print("<html><body><h1>Employee Details</h1><p>ID: "+ employee.getEmpID()
				+ "</p><p>Name: "+ employee.getEmpName()+"</p><p>Department: "+ employee.getDept()+
				"</p><p>Designation: "+employee.getDesignation()+"</p><p>Salary: "+employee.getSalary()+
				"</p></body></html");
	}

}
