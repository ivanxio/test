package com.ivan.test;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"app.jwt.secret=c29sby1wYXJhLXBydWViYXMtc29sby1wYXJhLXBydWViYXM=",
		"app.user.name=test",
		"app.user.password=test"
})
class TestApplicationTests {

	@Test
	void contextLoads() {
	}

}
