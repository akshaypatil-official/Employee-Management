package com.org.Confog;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.org.Entity.Employee;
import com.org.Reposetory.EmployeeRepo;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final EmployeeRepo empRepo;

    CustomUserDetailsService(EmployeeRepo empRepo) {
        this.empRepo = empRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // डेटाबेसमध्ये ईमेल शोधणे
        Employee employee = empRepo.findByEmail(email);
        
        if (employee == null) {
            throw new UsernameNotFoundException("Employee not found with email: " + email);
        }

        // Spring Security चा User Object रिटर्न करणे
        return User.builder()
                .username(employee.getEmail())
                .password(employee.getPassword()) // पासवर्ड Encoded (BCrypt) असावा
                .roles("USER")
                .build();
    }
}