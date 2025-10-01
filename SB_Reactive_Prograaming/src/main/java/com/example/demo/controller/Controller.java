package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.employee.EmployeeService;
import com.example.demo.model.Employee;

import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/employee")
public class Controller {
	@Autowired
	private EmployeeService employeeService;
	
	
	@GetMapping("/")
	public List<Employee> getEmployeeData(){
		return employeeService.getEmloyeeData();
	}
	
	@GetMapping(value ="/stream",produces = MediaType.TEXT_EVENT_STREAM_VALUE)
	public Flux<Employee> getEmployeeReactData(){
		return employeeService.getEmployeeReactData();
	}

}
