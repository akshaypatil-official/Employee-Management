package com.org.EmployeeController;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.org.Entity.Employee;
import com.org.Reposetory.EmployeeRepo;


@Controller
public class DashBoardController {

	private final EmployeeRepo employeeRepo;
	
	DashBoardController(EmployeeRepo employeeRepo) {
		this.employeeRepo = employeeRepo;
		
	}
	
	@GetMapping("/dashboard")
    public String dashBoard(Model model) {
        List<Employee> allEmployees = employeeRepo.findAll();
        LocalDate today = LocalDate.now();
        
        DateTimeFormatter dbFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        List<Employee> upcomingBirthdays = allEmployees.stream()
            .filter(emp -> emp.getDob() != null && !emp.getDob().isEmpty())
            .filter(emp -> {
                try {
                    // 1. Parse DB string to LocalDate
                    LocalDate birthDate = LocalDate.parse(emp.getDob(), dbFormatter);
                    
                    // 2. Change birth year to current year to check calendar day
                    LocalDate birthdayThisYear = birthDate.withYear(today.getYear());
                    
                    // If birthday already passed this year, check next year's date
                    if (birthdayThisYear.isBefore(today)) {
                        birthdayThisYear = birthdayThisYear.plusYears(1);
                    }
                    return !birthdayThisYear.isBefore(today) && !birthdayThisYear.isAfter(today.plusDays(7));
                } catch (Exception e) {
                    // Skip records with invalid date formats
                    return false;
                }
            })
            .collect(Collectors.toList());

        model.addAttribute("birthdayEmployees", upcomingBirthdays);
        
        return "dashboard";
    }
}
