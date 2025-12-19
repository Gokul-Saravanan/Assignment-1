package com.employee.api.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.employee.api.customException.ResourceNotFoundException;
import com.employee.api.model.Employee;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	List<Employee> employeeList = new ArrayList<>();

	@GetMapping("/employees")
	public List<Employee> getEmployees() {
		return employeeList;
	}

	@GetMapping("/employees/{id}")
	public Employee getEmployeesWithId(@PathVariable int id) throws ResourceNotFoundException {
		for (Employee employee : employeeList) {
			if (employee.getId() == id) {
				return employee;
			}
		}
		throw new ResourceNotFoundException("Employee with id "+id+" not found");
	}

	@PostMapping("/employees")
	public String addNewEmployee(@RequestBody List<Employee> employee) {
		employeeList.addAll(employee);
		return "Employees Added Successfully...";

	}

	@PutMapping("/employees/{id}")
	public String updateEmployee(@PathVariable int id) throws ResourceNotFoundException {		
		for (Employee employee : employeeList) {
			if (employee.getId() == id) {
				employee.setName("Gokul S");
				return "Employees Updated Successfully... "; 
			}
		}
		return "Employees Details Not Found";
	}

	@DeleteMapping("/employees/{id}")
	public String removeEmployee(@PathVariable int id) throws ResourceNotFoundException {
		for (Employee employee : employeeList) {
			if (employee.getId() == id) {
				employeeList.remove(employee);
				return "Employees Data Deleted Successfully...";
			}
		}
		throw new ResourceNotFoundException("Employee with id "+id+" not found");
	}

	// Problem 2

	@GetMapping("/search")
	public List<Employee> returnEmployeesWithCondtion(@RequestParam String dept) {
		List<Employee> emp = new ArrayList<Employee>();
		for (Employee employee2 : employeeList) {
			if (employee2.getDepartment().equalsIgnoreCase(dept)) {
				emp.add(employee2);
			}
		}
		return emp;
	}
	
	// Problem 4
	@PatchMapping("/{id}/updateName")
	public String updatename(@PathVariable int id, @RequestBody Map<String, String> newName) {
		for(Employee employee : employeeList) {
			if(employee.getId() == id) {
				employee.setName(newName.get("name"));
			}
		}
		return "Name updated Successfully";
	}
	
	// Problem 7
	@GetMapping("/filter")
	public List<Employee> getEmployeeWithSalary(@RequestParam double minSalary, @RequestParam double maxSalary,
			@RequestParam String dept) {
		List<Employee> empList = new ArrayList<Employee>();
		for (Employee employee : employeeList) {
			if (employee.getDepartment().equalsIgnoreCase(dept) && employee.getSalary() >= minSalary
					&& employee.getSalary() <= maxSalary) {
				empList.add(employee);
			}
		}
		return empList;
	}
}
