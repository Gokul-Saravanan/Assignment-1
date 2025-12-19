package com.employee.api.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.api.model.Company;
import com.employee.api.model.Department;

@RestController
@RequestMapping("/company")
public class CompanyController {
	
	// Problem 3

	@GetMapping("/details")
	public Company getCompanyDetails() {
		Company company = new Company();
		contructCompanyDetails(company);
		return company;
	}

	private void contructCompanyDetails(Company company) {
		List<Department> deptList = new ArrayList<Department>();
		Department dept = new Department();
		dept.setName("Engineering");
		dept.setHead("Riya");
		deptList.add(dept);
		dept.setName("Finance");
		dept.setHead("Aman");
		deptList.add(dept);
		company.setDepartment(deptList);
		company.setCompany("TechCorp");
		company.setLocation("Bangalore");
	}

}
