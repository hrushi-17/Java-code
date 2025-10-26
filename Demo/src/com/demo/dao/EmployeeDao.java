package com.demo.dao;

import java.util.List;

import com.demo.beans.Employee;

public interface EmployeeDao {
	
	void readFile(String string);

	boolean save(Employee e);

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
