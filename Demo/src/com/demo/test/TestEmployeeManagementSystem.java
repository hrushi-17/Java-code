package com.demo.test;

import java.util.List;
import java.util.Scanner;

import com.demo.beans.Employee;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceImpl;

public class TestEmployeeManagementSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		EmployeeService eservice = new EmployeeServiceImpl();
		eservice.readFile("Employee1.txt");
		
		int choice;
		do {
			System.out.println("1. Add New Employee\n" + "2. Display All\n" + "3. Search By ID\n"
					+ "4. Search by Name\n" + "5. Search By Salary\n" + "6. Update Salary\n" + "7. Delete By ID\n"
					+ "8. Delete By Salary\n"
					+ "9. Sort By ID\n10. Sort by Name\n11. Sort by Salary\n12.Save All Employee in File\n13.Exit\n Enter Choce: ");
			choice = sc.nextInt();
			switch(choice) {
			
			case 1->{
				
				boolean status = eservice.addNewEmployee();
				if(status) {
					System.out.println("Employee added succefully");
				}
				else {
					System.out.println("something went wrong");
				}
			}
			case 2->{
				eservice.displayAll();
//				List<Employee> elist = eservice.displayAll1();
//				elist.forEach(System.out::println);
			}
			
			case 3->{
				System.out.println("enter employee id to search: ");
				int id =sc.nextInt();
				Employee e = eservice.findEmpByID(id);
				List<Employee> elist = eservice.findEmpsByID(id);
				System.out.println(e);
				System.out.println(elist);
			}
			
			case 4->{
				System.out.println("enter employee name to search: ");
				String nm = sc.next();
				Employee e = eservice.findEmpByName(nm);
				List<Employee> elist = eservice.findEmpsByName(nm);
				System.out.println(e);
				System.out.println(elist);
				
			}
			
			case 6->{
				System.out.println("enter employee id to update salary: ");
				int id = sc.nextInt();
				System.out.println("enter employee updated salary: ");
				double sal =sc.nextDouble();
				boolean status = eservice.updateSalary(id,sal);
				if(status) {
					System.out.println("Employee salary updated succefully");
				}
				else {
					System.out.println("something went wrong");
				}
				
			}
			
			case 7->{
				System.out.println("enter the id to remove employee: ");
				int id = sc.nextInt();
				boolean status = eservice.removeEmployeeByID(id);
				if(status) {
					System.out.println("Employee removed succefully");
				}
				else {
					System.out.println("something went wrong");
				}
			}
			case 8->{
				System.out.println("Enter salary to remove employee");
				double sal = sc.nextDouble();
				boolean status = eservice.removeEmployeeBySal(sal);
				if(status) {
					System.out.println("Employee removed succefully");
				}
				else {
					System.out.println("something went wrong");
				}
			}
			
			case 9->{
				List<Employee> lst = eservice.sortEmpByID();
				lst.forEach(System.out::println);
				
			}
			
			case 10->{
				List<Employee> lst = eservice.sortEmpByName();
				lst.forEach(System.out::println);
			}
			
			case 11->{
				List<Employee> lst = eservice.sortEmpBySalary();
				lst.forEach(System.out::println);
			}
			
			case 12->{
				boolean status = eservice.addEmployeeFile("Employee1.txt");
				if(status) {
					System.out.println("Employee added in file succefully");
				}
				else {
					System.out.println("something went wrong");
				}
			}
			
			}
			
		}while(choice!=13);

	}

}
