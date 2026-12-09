package com.org.Entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "timesheets")
public class Timesheet {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   
    @Column(name = "record_date", nullable = false)
    private LocalDate recordDate;

    @Column(name = "check_in_time")
    private LocalTime checkInTime;

    @Column(name = "check_out_time")
    private LocalTime checkOutTime;

    @Column(name = "total_time_display")
    private String totalTimeDisplay;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @Column(name = "status_code", length = 20)
    private String statusCode;
    
    @Column(name = "Description", length = 50)
    private String description;
    
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false) 
    private Employee employee;

	public Timesheet(Long id, String employeeId, LocalDate recordDate, LocalTime checkInTime, LocalTime checkOutTime,
			String totalTimeDisplay, boolean isActive, String statusCode, String description) {
		super();
		this.id = id;
		this.recordDate = recordDate;
		this.checkInTime = checkInTime;
		this.checkOutTime = checkOutTime;
		this.totalTimeDisplay = totalTimeDisplay;
		this.isActive = isActive;
		this.statusCode = statusCode;
		this.description =description;
	}

	public Timesheet() {
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getRecordDate() {
		return recordDate;
	}

	public void setRecordDate(LocalDate recordDate) {
		this.recordDate = recordDate;
	}

	public LocalTime getCheckInTime() {
		return checkInTime;
	}

	public void setCheckInTime(LocalTime checkInTime) {
		this.checkInTime = checkInTime;
	}

	public LocalTime getCheckOutTime() {
		return checkOutTime;
	}

	public void setCheckOutTime(LocalTime checkOutTime) {
		this.checkOutTime = checkOutTime;
	}

	public String getTotalTimeDisplay() {
		return totalTimeDisplay;
	}

	public void setTotalTimeDisplay(String totalTimeDisplay) {
		this.totalTimeDisplay = totalTimeDisplay;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}


	
}
