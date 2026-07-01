package com.kce.employees.service;

import java.util.List;

import com.kce.employees.dao.EmployeeDAO;
import com.kce.employees.entity.Employee;

public class Administrator {
	private EmployeeDAO employeeDAO;
	public void addEmployee(Employee employee) {
		employeeDAO = new EmployeeDAO();
		employeeDAO.insertEmployee(employee);
	}
	public void updateEmployee(Employee updatedEmployee, int id) {
		employeeDAO = new EmployeeDAO();
		employeeDAO.updateEmployeeByID(updatedEmployee, id);
	}
	public void deleteEmployee(int id) {
		employeeDAO = new EmployeeDAO();
		employeeDAO.deleteEmployeeByID(id);
	}
	public Employee fetchEmployee(int id) {
		employeeDAO = new EmployeeDAO();
		return employeeDAO.fetchEmployeeByID(id);
	}
	public List<Employee> fetchAllEmployees(){
		employeeDAO = new EmployeeDAO();
		return employeeDAO.fetchAllEmployees();
	}
}
