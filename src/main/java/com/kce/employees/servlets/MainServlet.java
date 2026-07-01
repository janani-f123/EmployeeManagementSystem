package com.kce.employees.servlets;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.kce.employees.entity.Employee;
import com.kce.employees.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation = request.getParameter("operation");
		System.out.println(operation);
		if("add".equals(operation)) {
			response.sendRedirect("addEmployee.html");
		}else if("fetchByID".equals(operation)) {
			response.sendRedirect("viewByID.html");
		}else if("viewAll".equals(operation)) {
			Administrator admin = new Administrator();
			List<Employee> employeeList = admin.fetchAllEmployees();
			if(employeeList!=null&&!employeeList.isEmpty()) {
			request.setAttribute("employeeList", employeeList);
			RequestDispatcher rd = request.getRequestDispatcher("viewAllEmployees.jsp");
			rd.forward(request,response);
			}else {
				response.setContentType("text/html");
				PrintWriter out = response.getWriter();
				out.print("<html><body><h1>No record exists!</h1></body></html>");
			}
		}
	}

}
