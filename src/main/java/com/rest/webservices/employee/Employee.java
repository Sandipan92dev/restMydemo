package com.rest.webservices.employee;

import java.time.LocalDate;

public class Employee {
	
	private Integer id;
	private String name;
	private LocalDate birthdate;
	
	public Employee(Integer id, String name, LocalDate birthdate) { // constructor
		super();
		this.id = id;
		this.name = name;
		this.birthdate = birthdate;
	}
		// getters and setters
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDate getBirthdate() {
		return birthdate;
	}

	public void setBirthdate(LocalDate birthdate) {
		this.birthdate = birthdate;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", birthdate=" + birthdate + "]";
	}
	
	
	
	

}
