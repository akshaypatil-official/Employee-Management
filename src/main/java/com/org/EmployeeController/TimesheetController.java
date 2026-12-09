package com.org.EmployeeController;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.org.Entity.Employee;
import com.org.Entity.Timesheet;
import com.org.Reposetory.TimesheetRepository;
import com.org.Service.TimesheetService;

import jakarta.servlet.http.HttpSession;

@Controller
public class TimesheetController {

	private final TimesheetService timesheetService;

	private final TimesheetRepository timesheetRepository;
	
    TimesheetController(TimesheetService timesheetService, TimesheetRepository timesheetRepository) {
        this.timesheetService = timesheetService;
        this.timesheetRepository =timesheetRepository;
    }

	
	@GetMapping("/timesheet")
	public String timesheet() {
		
		return "timesheet";
	}
	
	

	@PostMapping("/timesheets/save")
	public String saveTimesheet(@ModelAttribute("timesheet") Timesheet timesheet, HttpSession session) {
	    
	    // 1. Fetch the logged-in employee object directly from the HTTP Session
	    Employee loggedInUser = (Employee) session.getAttribute("employee");
	    
	    // 2. Safety check: Redirect to login if the session expired or is empty
	    if (loggedInUser == null) {
	        return "redirect:/login"; 
	    }
	    
	    try {
	        // 3. Link the session's Employee to this timesheet
	        timesheet.setEmployee(loggedInUser);
	        timesheet.setActive(true);
	        
	        // 4. Save using your repository
	        timesheetRepository.save(timesheet);
	        
	        return "redirect:/timesheets?success";
	        
	    } catch (Exception e) {
	        return "redirect:/timesheets?error=" + URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
	    }
	}

}
