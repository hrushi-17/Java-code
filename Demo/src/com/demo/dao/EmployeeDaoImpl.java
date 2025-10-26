package com.demo.dao;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.demo.beans.Employee;

public class EmployeeDaoImpl implements EmployeeDao {

	static List<Employee> elist;
	static {
		elist = new ArrayList<>();
		
		
		elist.add(new Employee(102,"hrushi2",70000,LocalDate.of(2000, 02, 04)));
		elist.add(new Employee(101,"hrushi",80000,LocalDate.of(2000, 02, 04)));
		elist.add(new Employee(103,"hrush3",75000,LocalDate.of(2000, 02, 04)));
	}
	
	@Override
	public void readFile(String string) {
		// TODO Auto-generated method stub
		
		File f = new File("Employee1.txt");
	    if (f.exists()) {
	        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
	            while (true) {
	                try {
	                    Employee e = (Employee) ois.readObject();
	                    elist.add(e);
	                } catch (EOFException eof) {
	                    // ✅ End of file reached — break loop
	                    break;
	                } catch (ClassNotFoundException e) {
	                    e.printStackTrace();
	                }
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    } else {
	        System.out.println("File not found: " + "Employee1.txt");
	    }
		
	}
	
	@Override
	public boolean save(Employee e) {
		// TODO Auto-generated method stub
		return elist.add(e);
	}


	@Override
	public void displayAll() {
		// TODO Auto-generated method stub
		elist.forEach(System.out::println);
	}


//	@Override
//	public List<Employee> displayAll1() {
//		// TODO Auto-generated method stub
//		return elist;
//	}


	@Override
	public boolean removeEmployeeByID(int id) {
		// TODO Auto-generated method stub
		for(Employee e : elist) {
			if(e.getEmpId()==id) {
				return elist.remove(e);
			}
		}
		return false;
	}


	@Override
	public boolean removeEmployeeBySal(double sal) {
		// TODO Auto-generated method stub
		for(Employee e:elist) {
			if(e.getEmpSal()==sal) {
				return elist.remove(e);
			}
		}
		return false;
	}

	@Override
	public boolean addEmployeeFile(String string) {
		// TODO Auto-generated method stub
		
		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(string))){
			
			
			for(Employee e:elist) {
				oos.writeObject(e);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return true;
	}

	@Override
	public Employee findEmpByID(int id) {
		// TODO Auto-generated method stub
		
		Optional<Employee> op = elist.stream()
									.filter(e->e.getEmpId()==id)
									.findFirst();
		if(op.isPresent()) {
			return op.get();
		}
		
		return null;
	}

	@Override
	public List<Employee> findEmpsByID(int id) {
		// TODO Auto-generated method stub
		
		List<Employee> op = elist.stream()
								.filter(e->e.getEmpId()==id)
								.collect(Collectors.toList());
		
		if(op!=null) {
			return op;
		}
		return null;
	}

	@Override
	public Employee findEmpByName(String nm) {
		// TODO Auto-generated method stub
		Optional<Employee> op = elist.stream()
									.filter(e->e.getEmpName().equals(nm))
									.findFirst();
		if(op.isPresent()) {
			return op.get();
		}
		return null;
	}

	@Override
	public List<Employee> findEmpsByName(String nm) {
		// TODO Auto-generated method stub
		
		List<Employee> op = elist.stream()
								.filter(e->e.getEmpName().equals(nm))
								.collect(Collectors.toList());
		if(op!=null) {
			return op;
		}
		return null;
	}

	@Override
	public boolean updateSalary(int id, double sal) {
		// TODO Auto-generated method stub
		
		Employee emp = findEmpByID(id);
		emp.setEmpSal(sal);
		
		return true;
	}

	@Override
	public List<Employee> sortEmpByID() {
		// TODO Auto-generated method stub
		elist.sort(null);
		return elist;
	}

	@Override
	public List<Employee> sortEmpByName() {
		// TODO Auto-generated method stub
		
		elist.sort(null);
		return elist;
	}

	@Override
	public List<Employee> sortEmpBySalary() {
		// TODO Auto-generated method stub
		
		elist.sort(new com.demo.compare.SalaryCompare());
		return elist;
	}

	

}
