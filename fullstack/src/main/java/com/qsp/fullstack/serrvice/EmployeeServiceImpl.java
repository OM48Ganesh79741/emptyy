package com.qsp.fullstack.serrvice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.fullstack.entity.Employee;
import com.qsp.fullstack.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService
{
	@Autowired
	private  EmployeeRepository employeerepository;

	@Override
	public Page<Employee> getAllEmployeepage(Pageable pageable) {
	    return employeerepository.findAll(pageable);
	}

	@Override
	public List<Employee> getAllEmployee() {
		
		return employeerepository.findAll();
	}

	@Override
	public Employee getEmployeetById(Long employeeid) {
		
		return employeerepository.findById(employeeid).get();
	}

	@Override
	public Employee addEmployee(Employee employee)
	{
		
		return employeerepository.save(employee);
	}

	@Override
	public Employee updateEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return employeerepository.save(employee);
	}

	@Override
	public String deleteEmployee(Employee employee) {
		
		employeerepository.delete(employee);
		return "emplyee is deleted succesfully"+employee.getEmpid();
	}

}
