package io.github.lossantis.budgeting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest()
@ActiveProfiles("test")
@EnabledIfSystemProperty(named = "OPENAI_API_KEY", matches = ".+")
class BudgetingApplicationTests {

	@Test
	void contextLoads() {
	}

}
