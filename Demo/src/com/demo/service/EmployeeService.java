package com.demo.service;

import java.util.List;

import com.demo.beans.Employee;

public interface EmployeeService {

	void readFile(String string);
	
	boolean addNewEmployee();

	void displayAll();

//	List<Employee> displayAll1();

	boolean removeEmployeeByID(int id);

	boolean removeEmployeeBySal(double sal);

	boolean addEmployeeFile(String string);

	Employee findEmpByID(int id);

	List<Employee> findEmpsByID(int id);

	Employee findEmpByName(String nm);

	List<Employee> findEmpsByName(String nm);

	boolean updateSalary(int id, double sal);

	List<Employee> sortEmpByID();

	List<Employee> sortEmpByName();

	List<Employee> sortEmpBySalary();

	

}
