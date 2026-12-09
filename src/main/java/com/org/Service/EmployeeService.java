package com.org.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.org.Entity.Employee;
import com.org.Reposetory.EmployeeRepo;

@Service
public class EmployeeService {

	private final EmployeeRepo employeeRepo;

    EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }
	
	public Employee addEmployee(Employee employee) {
		
		Employee save= employeeRepo.save(employee);
		
		return save;
	}
	
	public List<Employee> getAllEmployee(){
		
		List <Employee> findAll = employeeRepo.findAll();
		
		return findAll;
	}


	public boolean resetPassword(String email, String oldPassword, String newPassword) {
	    // 1. Find the user in the database
	    Employee employee = employeeRepo.findByEmail(email);
	    
	    // 2. Check if user exists and old password matches
	    if (employee != null) {
	        if (employee.getPassword().equals(oldPassword)) {
	            employee.setPassword(newPassword);
	            employeeRepo.save(employee);
	            return true; 
	        }
	    }
	    return false; 
	}

}
