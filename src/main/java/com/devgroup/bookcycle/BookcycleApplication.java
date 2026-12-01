package com.devgroup.bookcycle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class BookcycleApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookcycleApplication.class, args);

	}
}
