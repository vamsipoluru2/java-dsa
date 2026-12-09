package com.java.learning;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

//junit5 test case
class ReverseStringTest {

	@Test
	void test() {
		ReverseString reverse = new ReverseString();
		String actual=reverse.reverseString("java");
		assertEquals("avaj",actual);
		//or 		assertEquals("avaj",reverse.reverseString("java"));

	}

}

//@Test Annotation in Java (JUnit)
//- @Test marks a method as a test case that the JUnit framework should execute.
//- It is used to verify whether a particular method or functionality works as expected.
//- JUnit automatically discovers and executes methods annotated with @Test without requiring a main() method.
//- The test passes if all assertions succeed and no unexpected exceptions occur; otherwise, it fails.