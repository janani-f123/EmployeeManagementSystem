package com.kce.employees.servlets;

import java.io.IOException;

import com.kce.employees.entity.Employee;
import com.kce.employees.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/viewAll")
public class ViewAllServlet extends HttpServlet {
	Administrator admin = new Administrator();
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id= Integer.valueOf(request.getParameter("id"));
		String option = request.getParameter("option");
		if(option.equals("edit")) {
			Employee employee = admin.fetchEmployee(id);
			request.setAttribute("employee", employee);
			RequestDispatcher rd = request.getRequestDispatcher("editEmployee.jsp");
			rd.forward(request, response);
		}else if(option.equals("delete")) {
			admin.deleteEmployee(id);
		}
	}

}
