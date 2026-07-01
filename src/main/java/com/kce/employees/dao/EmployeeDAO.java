package com.kce.employees.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.kce.employees.entity.Employee;
import com.kce.employees.util.HibernateUtil;

public class EmployeeDAO {
	private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
	Session session;
	public void insertEmployee(Employee employee) {
		session = sessionFactory.openSession();
		session.getTransaction().begin();
		session.persist(employee);
		session.getTransaction().commit();
	}
	public void updateEmployeeByID(Employee updatedEmployee, int id) {
		session = sessionFactory.openSession();
		session.getTransaction().begin();
		Employee employee = session.get(Employee.class, id);
		employee.setEmpName(updatedEmployee.getEmpName());
		employee.setDept(updatedEmployee.getDept());
		employee.setDesignation(updatedEmployee.getDesignation());
		employee.setSalary(updatedEmployee.getSalary());
		session.merge(employee);
		session.getTransaction().commit();
	}
	public void deleteEmployeeByID(int id) {
		session = sessionFactory.openSession();
		session.getTransaction().begin();
		Employee employee = session.get(Employee.class, id);
		session.remove(employee);
		session.getTransaction().commit();
	}
	public Employee fetchEmployeeByID(int id) {
		session = sessionFactory.openSession();
		session.getTransaction().begin();
		Employee employee = session.get(Employee.class, id);
		session.getTransaction().commit();
		return employee;
	}
	public List<Employee> fetchAllEmployees(){
		session = sessionFactory.openSession();
		session.getTransaction().begin();
		List<Employee> employeeList = session.createQuery("FROM Employee").list();
		session.getTransaction().commit();
		return employeeList;
	}
}
