package com.demo.compare;

import java.util.Comparator;

import com.demo.beans.Employee;

public class SalaryCompare implements Comparator<Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
		// TODO Auto-generated method stub
		return Double.compare(o1.getEmpSal(),o2.getEmpSal());
	}

}
