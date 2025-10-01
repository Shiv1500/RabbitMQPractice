package com.example.demo.dao;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.stereotype.Component;

import com.example.demo.model.Employee;

import reactor.core.publisher.Flux;

@Component
public class EmployeeDao {

	private static void sleepExceution(int i) {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static List<Employee> getEmployeeData(){
		return IntStream.rangeClosed(1, 10)
		.peek(EmployeeDao::sleepExceution)
		.peek(i -> System.out.println("Processing count "+i))
		.mapToObj((e)-> new Employee(e,"Employee"+e))
		.collect(Collectors.toList());
	}
	
	public static Flux<Employee> getEmployeeStreamData(){
		return Flux.range(1, 10)
		.delayElements(Duration.ofSeconds(1))
		.doOnNext(i -> System.out.println("Processing count in stream flow : " + i))
		.map((e)-> new Employee(e,"Employee"+e));
		
	}
	
	public Flux<Employee> getEmployeeList() {
		return Flux.range(1, 10)
				.doOnNext(i -> System.out.println("Processing count in stream flow : " + i))
				.map((e)-> new Employee(e,"Employee"+e));
	}
	
	
}
