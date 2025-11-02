package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GreetingTest {

	@Test
	void testHelloBasic() {
		assertEquals("Hello", new Greeting().hello());
	}

	@Test
	void testHelloNull() {
		assertEquals("Hello", new Greeting().hello(null));
	}
}
