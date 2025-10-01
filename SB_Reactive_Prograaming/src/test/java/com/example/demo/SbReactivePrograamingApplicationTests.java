package com.example.demo;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.log;

import javax.management.RuntimeErrorException;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@SpringBootTest
class SbReactivePrograamingApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void testMono() {
		Mono<?> just = Mono.just("shivam")
				//.then(Mono.error( new RuntimeException("erro occured while run Mono app")))
		.log();
		just.subscribe(System.out::println,(e) -> System.out.println(e));
	}
	
	@Test
	void testFlux() {
		Flux<String> just = Flux.just("java","Spring boot","hibernate")
		.concatWithValues("microservice")
		.concatWith(Flux.error( new RuntimeException("erro occured while run Flux app"))).log();
		just.subscribe(System.out::println, e -> System.out.println(e));
	}
}
