package com.org.EmployeeController;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.org.Entity.Employee;
import com.org.Reposetory.EmployeeRepo;
import com.org.Service.EmployeeService;

import jakarta.servlet.http.HttpSession;


@Controller
public class EmpController {

	private final EmployeeRepo empRepo;
 
	private final EmployeeService empService;
	
	EmpController(EmployeeRepo empRepo, EmployeeService empService ) {
		this.empRepo = empRepo;
		this.empService= empService;
	}
	
	@GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/home")
    public String homePage(Principal principal, HttpSession session, Model model) {
        if (principal == null) {
            return "redirect:/login";
        }

        // Spring Security ने Login केलेल्या कर्मचाऱ्याचा ईमेल मिळवणे
        String email = principal.getName();
        Employee employee = empRepo.findByEmail(email);

        if (employee != null) {
            session.setAttribute("userId", employee.getUserId());
            session.setAttribute("employee", employee);
            return "timesheet"; // timesheet.html ओपन होईल
        }

        return "redirect:/login?error";
    }
	
	@GetMapping("/logout")
    public String logout(HttpSession session) {
       
        session.invalidate(); 
      
        return "redirect:/?logout=true";
    }
	
	 @GetMapping("/forgot-password") 
	    public String forgotPassword() { 
	        return "forgot-password"; // Looks for forgot-password.html in src/main/resources/templates/
	    }

	   
	 @PostMapping("/forgot-password")
	    public String handlePasswordReset(
	            @RequestParam("username") String username,
	            @RequestParam("password") String oldPassword,
	            @RequestParam("newPassword") String newPassword,
	            RedirectAttributes redirectAttributes) {
	        
	        // Call the service logic
	        boolean isResetSuccessful = empService.resetPassword(username, oldPassword, newPassword);

	        if (isResetSuccessful) {
	            // Add a temporary flash message for the login page
	            redirectAttributes.addFlashAttribute("successMessage", "Password updated successfully!");
	            return "redirect:/"; // Go to login page
	        } else {
	            // Add error message and redirect back to the forgot password page
	            redirectAttributes.addFlashAttribute("errorMessage", "Invalid email or incorrect old password.");
	            return "redirect:/forgot-password"; 
	        }
	    }
	
	 
	
	@GetMapping("/setting")
	public String setting() {
		
		return "setting";
	}
	
	@PostMapping("/update-password")
	public String updatePassword(@RequestParam("password") String password, @RequestParam("newPassword")String newPassword, @RequestParam("newPassword2")String newPassword2, HttpSession session, Model model) {
		System.out.println(password+"-"+newPassword+"-"+newPassword2);
		
		Object attribute = session.getAttribute("user_Id");
		
		int userId = Integer.parseInt(attribute.toString());
		
		Employee employee = empRepo.findByUserIdAndPassword(userId, password);
		
		if(employee != null && newPassword.equals(newPassword2)) {
			employee.setPassword(newPassword2);
			empRepo.save(employee);
			model.addAttribute("error", false);
		}else {
			model.addAttribute("error", true);
			return "setting";
		}
		return "redirect:/";
	}
	
}
