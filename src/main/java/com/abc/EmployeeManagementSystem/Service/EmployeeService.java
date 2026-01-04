package com.abc.EmployeeManagementSystem.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.abc.EmployeeManagementSystem.Entity.Employee;
import com.abc.EmployeeManagementSystem.Repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	private final EmployeeRepository repo;
	public EmployeeService(EmployeeRepository repo) {
		this.repo = repo;	
	}
	
	public List<Employee> getAll(){
		return repo.findAll();
	}
	
	public Employee getById(Long Id) {
		return repo.findById(Id).orElse(null);
	}
	
	public Employee save(Employee emp) {
		return repo.save(emp);
	}
	
	public void delete(Long id) {
		repo.deleteById(id);
	}
	
	public Employee update(Long id, Employee emp) {
		Employee existingReord = repo.findById(id).orElseThrow
				(() -> new RuntimeException("Employee not found by given Id " + id));
		existingReord.setName(emp.getName());
		existingReord.setRole(emp.getRole());
		return repo.save(existingReord);
	}
}
