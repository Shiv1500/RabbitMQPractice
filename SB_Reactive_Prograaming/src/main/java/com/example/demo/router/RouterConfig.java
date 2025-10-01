package com.example.demo.router;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.example.demo.handler.EmployeeHandler;

@Configuration
public class RouterConfig {

	@Autowired
	private EmployeeHandler employeeHandler;

	@Bean
	public RouterFunction<ServerResponse> routerFunction(){
		return RouterFunctions.route()
				.GET("router/employees",employeeHandler::loadEmloyee)
				.GET("router/employee/{input}",employeeHandler::findEmployee)
				.GET("router/employees/stream",employeeHandler::getEmployee)
				.POST("router/employee/save",employeeHandler:: saveCustomer)
				.build();
	}


}
