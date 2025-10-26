package com.demo.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import com.demo.beans.Employee;
import com.demo.dao.EmployeeDao;
import com.demo.dao.EmployeeDaoImpl;

public class EmployeeServiceImpl implements EmployeeService {

	EmployeeDao edao = new EmployeeDaoImpl();
	
	@Override
	public void readFile(String string) {
		// TODO Auto-generated method stub
		edao.readFile(string);
	}
	
	@Override
	public boolean addNewEmployee() {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee ID:");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Employee Name:");
		String name = sc.nextLine();
		System.out.print("Enter Employee Salary:");
		double sal = sc.nextDouble();
		System.out.print("Enter Date of Joining(YYYY/MM/DD):");
		String dt = sc.next();
		LocalDate ldt = LocalDate.parse(dt,DateTimeFormatter.ofPattern("yyy/MM/dd"));
		
		Employee e = new Employee(id,name,sal,ldt);
		
		
		return edao.save(e);
	}


	@Override
	public void displayAll() {
		// TODO Auto-generated method stub
		edao.displayAll();
	}


//	@Override
//	public List<Employee> displayAll1() {
//		// TODO Auto-generated method stub
//		return edao.displayAll1();
//	}


	@Override
	public boolean removeEmployeeByID(int id) {
		// TODO Auto-generated method stub
		return edao.removeEmployeeByID(id);
	}


	@Override
	public boolean removeEmployeeBySal(double sal) {
		// TODO Auto-generated method stub
		return edao.removeEmployeeBySal(sal);
	}

	@Override
	public boolean addEmployeeFile(String string) {
		// TODO Auto-generated method stub
		return edao.addEmployeeFile(string);
	}

	@Override
	public Employee findEmpByID(int id) {
		// TODO Auto-generated method stub
		return edao.findEmpByID(id);
	}

	@Override
	public List<Employee> findEmpsByID(int id) {
		// TODO Auto-generated method stub
		return edao.findEmpsByID(id);
	}

	@Override
	public Employee findEmpByName(String nm) {
		// TODO Auto-generated method stub
		return edao.findEmpByName(nm);
	}

	@Override
	public List<Employee> findEmpsByName(String nm) {
		// TODO Auto-generated method stub
		return edao.findEmpsByName(nm);
	}

	@Override
	public boolean updateSalary(int id, double sal) {
		// TODO Auto-generated method stub
		return edao.updateSalary(id,sal);
	}

	@Override
	public List<Employee> sortEmpByID() {
		// TODO Auto-generated method stub
		return edao.sortEmpByID();
	}

	@Override
	public List<Employee> sortEmpByName() {
		// TODO Auto-generated method stub
		return edao.sortEmpByName();
	}

	@Override
	public List<Employee> sortEmpBySalary() {
		// TODO Auto-generated method stub
		return edao.sortEmpBySalary();
	}


	

}
