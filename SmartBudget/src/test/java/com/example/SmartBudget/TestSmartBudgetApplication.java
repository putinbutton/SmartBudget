package com.example.SmartBudget;

import org.springframework.boot.SpringApplication;

public class TestSmartBudgetApplication {

	public static void main(String[] args) {
		SpringApplication.from(SmartBudgetApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
