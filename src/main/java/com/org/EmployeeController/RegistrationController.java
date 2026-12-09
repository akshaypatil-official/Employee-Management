package com.org.EmployeeController;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.org.Entity.Employee;
import com.org.Reposetory.EmployeeRepo;
import com.org.Service.EmployeeService;

import jakarta.servlet.http.HttpSession;


@Controller
public class RegistrationController {

	private final EmployeeRepo empRepo;
	
	private final EmployeeService empService;

	RegistrationController(EmployeeService empService, EmployeeRepo empRepo) {
		this.empService = empService;
		this.empRepo = empRepo;
	}
	
	@GetMapping("/add-employee")
	public String addEmployee() {
		
		
		return "add-employee";
	}
	
	@GetMapping("/all-employee")
	public String allEmployee(Model model) {
		
		List <Employee> allEmployee = empService.getAllEmployee();
		model.addAttribute("allEmployee",allEmployee);
		return "all-employee";
	}
	
	@GetMapping("/profile")
	public String myProfile(HttpSession session, Model model) {
		
		Object attribute = session.getAttribute("userId");
		
		int userId = Integer.parseInt(attribute.toString());
		Employee employee = empRepo.findById(userId).get();
		model.addAttribute("employee",employee);
		
		System.out.println("object:-"+userId);
		
		
		return "profile";
	}
	
	
	@PostMapping("/save-employee")
	public String saveEmployee(@ModelAttribute Employee employee) {
		employee.setPassword(employee.getDob());
		Employee save =empService.addEmployee(employee);
		
		return "redirect:/all-employee";
	}
	
	@GetMapping("/edit-record")
	public String editRecord(@RequestParam("id")int user_id, Model model) {
		
		System.out.println("Id: "+ user_id);
		Employee employee = empRepo.findById(user_id).get();
		model.addAttribute("employee",employee);
		return "edit-record";
	}
	
	@PostMapping("/edit-employee")
	public String updateRecord(@ModelAttribute Employee employee) {
	    
	    int id = employee.getUserId();
	    System.out.println("my Id show : " + id); 
	    
	    // 1. Use findById safely without calling .get() directly on an empty Optional
	    java.util.Optional<Employee> optionalEmp = empRepo.findById(id);
	    
	    if(optionalEmp.isPresent()) {
	        Employee existingEmp = optionalEmp.get();
	        
	        // 2. Check if the submitted password is blank
	        if(employee.getPassword() == null || employee.getPassword().trim().isEmpty()) {
	            // Keep the old password from the database
	            employee.setPassword(existingEmp.getPassword());
	        }
	        
	        // 3. Save the updated employee object
	        empRepo.save(employee);         
	    }
	    
	    return "redirect:/all-employee";
	}

	
	@GetMapping("/deleteRecord")
	public String deleteRecord(@RequestParam("id") int id) {
		
		empRepo.deleteById(id);
		
		return "redirect:/all-employee";
	}
}
