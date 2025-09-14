package com.qsp.fullstack.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.fullstack.entity.Employee;
import com.qsp.fullstack.repository.EmployeeRepository;
import com.qsp.fullstack.serrvice.EmployeeService;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class employeeController 
{ 
	@Autowired
	private  EmployeeRepository employeerepository;

	@Autowired
    private EmployeeService emplyeeService;
	
	@GetMapping("/employeeall")
	public ResponseEntity<List<Employee> >getAllEmployee()
	{
		return ResponseEntity.ok(emplyeeService.getAllEmployee());
	}
	
	@GetMapping("/employee/{id}")
	public ResponseEntity<Employee>getEmployeeByid(@PathVariable("id") Long id)
	{
		return ResponseEntity.ok(emplyeeService.getEmployeetById(id));
	}
	
	
	@PostMapping("/employee")
	public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee)
	{
		return ResponseEntity.ok(emplyeeService.addEmployee(employee));
	}
	
	@PatchMapping("/employee/{employeeid}")
	public ResponseEntity<Employee> updateeEmployee(@PathVariable("employeeid") Long employeeid,  @RequestBody Employee employee)
	{
		Employee empobj=emplyeeService.getEmployeetById(employeeid);
		if(empobj!=null)
		{
			
			empobj.setManager(employee.getManager());
			empobj.setName(employee.getName());
			empobj.setSalary(employee.getSalary());
		}
		  return ResponseEntity.ok(emplyeeService.updateEmployee(employee));
	
		
	}	
	
	@DeleteMapping("/employee/{employeeid}")
	public ResponseEntity<String> updateeEmployee(@PathVariable("employeeid") Long employeeid)
	{
           
		Employee empobj=emplyeeService.getEmployeetById(employeeid);
		
		String deleteMsg=null;
		if(empobj!=null)
		{
			deleteMsg=emplyeeService.deleteEmployee(empobj);
		}
		return ResponseEntity.ok(deleteMsg);
		
		
	}
	
	
	@GetMapping("/pagination")
    public ResponseEntity<?> getAllpage( @RequestParam(defaultValue ="0") int page,@RequestParam(defaultValue = "3") int size) 
	{
        Pageable pageable = PageRequest.of(page, size);
        Page<Employee> empPage=null;
		try {
			empPage = emplyeeService.getAllEmployeepage(pageable);
		   
		} 
		catch (Exception e) {
		
			e.printStackTrace();
		}
        return ResponseEntity.ok(empPage);
        
        
  //      try direct return works
//		Page<Employee> empPage1=employeerepository.findAll(PageRequest.of(page, size));
//		return  ResponseEntity.ok(empPage1);
    }

   

	

}
