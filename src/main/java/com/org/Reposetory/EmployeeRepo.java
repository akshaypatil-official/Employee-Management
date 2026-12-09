package com.org.Reposetory;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.org.Entity.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

	public Employee findByEmailAndPassword(String email,String password);

	public Employee findByUserIdAndPassword(int userId, String password);

	public Employee findByEmail(String email);
	
	


}
