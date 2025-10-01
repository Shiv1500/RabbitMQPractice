package com.example.demo.handler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.example.demo.dao.EmployeeDao;
import com.example.demo.model.Employee;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class EmployeeHandler {

	@Autowired
	private EmployeeDao employeeDao;


	public Mono<ServerResponse> loadEmloyee(ServerRequest request) {
		Flux<Employee> employeeList = employeeDao.getEmployeeList();
		return ServerResponse.ok().body(employeeList,Employee.class);
	}

	public Mono<ServerResponse> findEmployee(ServerRequest request) {
		int employeeId = Integer.valueOf(request.pathVariable("input"));
		Mono<Employee> mono = employeeDao.getEmployeeList().filter(e -> e.getEmpId() == employeeId).next();
		return ServerResponse.ok().body(mono,Employee.class);
	}

	public Mono<ServerResponse> getEmployee(ServerRequest request) {
		Flux<Employee> employeeStreamData = EmployeeDao.getEmployeeStreamData();
		return ServerResponse.ok()
				.contentType(MediaType.TEXT_EVENT_STREAM)
				.body(employeeStreamData,Employee.class);
	}

	  public Mono<ServerResponse> saveCustomer(ServerRequest request){
	        Mono<Employee> employeeMono = request.bodyToMono(Employee.class);
	        Mono<String> saveResponse = employeeMono.map(dto -> dto.getEmpId() + ":" + dto.getEmpName());
	        return ServerResponse.ok().body(saveResponse,String.class);
	    }

}
