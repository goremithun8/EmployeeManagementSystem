package com.abc.EmployeeManagementSystem.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abc.EmployeeManagementSystem.Entity.Employee;
import com.abc.EmployeeManagementSystem.Service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:3001"})
public class EmployeeController {
	private final EmployeeService service;
	
	public EmployeeController(EmployeeService service) {
		this.service=service;
	}
	
	//Create
	@PostMapping("/Add")
	public Employee create(@RequestBody Employee emp) {
		return service.save(emp);
	}
	
	//Read All
	@GetMapping("/All")
	public List<Employee> getAll(){
		return service.getAll();
	}
	
	//Read one
	@GetMapping("/{id}")
	public Employee getById(@PathVariable Long id) {
		return service.getById(id);
	}
	
	//Update
	@PutMapping("/{id}")
	public Employee update(@PathVariable Long id, @RequestBody Employee emp) {
		return service.update(id, emp);
	}
	
	//Delete
	@DeleteMapping("/{id}")
	public String  delete(@PathVariable Long id) {
		 service.delete(id);
		return "Employee is delete " + id;
	}
}
