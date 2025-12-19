package com.employee.api.model;

import java.util.List;

public class Company {
	String company;
	String location;
	List<Department> department;

	/**
	 * @return the company
	 */
	public String getCompany() {
		return company;
	}

	/**
	 * @param company the company to set
	 */
	public void setCompany(String company) {
		this.company = company;
	}

	/**
	 * @return the location
	 */
	public String getLocation() {
		return location;
	}

	/**
	 * @param location the location to set
	 */
	public void setLocation(String location) {
		this.location = location;
	}

	/**
	 * @return the department
	 */
	public List<Department> getDepartment() {
		return department;
	}

	/**
	 * @param department the department to set
	 */
	public void setDepartment(List<Department> department) {
		this.department = department;
	}

}
