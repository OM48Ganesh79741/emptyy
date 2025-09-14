package com.qsp.fullstack.serrvice;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import com.qsp.fullstack.entity.Employee;

@Service
public interface EmployeeService
{
   List<Employee> getAllEmployee();
   Employee getEmployeetById(Long employeeid);
   Employee addEmployee(Employee employee);
   Employee updateEmployee(Employee employee);
   String deleteEmployee(Employee employee);
   Page<Employee> getAllEmployeepage(Pageable pageable);

   
   
   
   
}
