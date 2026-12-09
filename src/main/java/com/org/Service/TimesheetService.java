package com.org.Service;


import org.springframework.stereotype.Service;

import com.org.Entity.Employee;
import com.org.Entity.Timesheet;
import com.org.Reposetory.EmployeeRepo;
import com.org.Reposetory.TimesheetRepository;

@Service
public class TimesheetService {

	private final EmployeeRepo employeeRepo;
	
	 private final TimesheetRepository timesheetRepository;

	TimesheetService(TimesheetRepository timesheetRepository, EmployeeRepo employeeRepo) {
		this.timesheetRepository = timesheetRepository;
		this.employeeRepo = employeeRepo;
	}
	
	 public void saveTimesheet(Timesheet timesheet, String principalName) {
	        // NOTE: Change 'findByEmail' to whatever method you use to find users (e.g., findByUsername)
	        Employee currentEmployee = employeeRepo.findByEmail(principalName);
	        
	        if (currentEmployee == null) {
	            throw new RuntimeException("Logged-in employee details not found in database.");
	        }
	       
	        timesheet.setEmployee(currentEmployee);        
	        // 3. Save to database (now employee_id won't be null)
	        timesheetRepository.save(timesheet);
	    }
	}
