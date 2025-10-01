package com.example.demo.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.EmployeeDao;
import com.example.demo.model.Employee;

import reactor.core.publisher.Flux;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeDao employeeDao;
	
	
	public List<Employee> getEmloyeeData() {
		long startTime = System.currentTimeMillis();
		List<Employee> employeeData = EmployeeDao.getEmployeeData();
		long endTime = System.currentTimeMillis();
		System.out.println("Total exection time "+ (endTime - startTime));
		return employeeData;
	}
	
	public Flux<Employee> getEmployeeReactData() {
		long startTime = System.currentTimeMillis();
		Flux<Employee> employeeReactData = EmployeeDao.getEmployeeStreamData();
		long endTime = System.currentTimeMillis();
		System.out.println("Total exection time "+ (endTime - startTime));
		return employeeReactData;
	}

}
