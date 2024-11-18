package uk.ac.ucl.comp0010.group29;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest
class Group29ApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void testMain() {
		assertDoesNotThrow(() -> Group29Application.main(new String[] {}));
	}
}
