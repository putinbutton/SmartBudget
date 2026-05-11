package com.example.SmartBudget;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
@Disabled("Requires Docker/Testcontainers")
@Import(TestcontainersConfiguration.class)
@SpringBootTest
class SmartBudgetApplicationTests {

	@Test
	void contextLoads() {
	}

}
