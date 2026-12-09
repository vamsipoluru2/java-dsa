package com.java.learning;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ReverseStringTest {

	@Test
	void testReverseString_OneWord() {
		ReverseString reverse = new ReverseString();
		  assertEquals("avaj",reverse.reverseString("java"));
	}
	@Test
	void testReverseString_MultipleWords() {
		ReverseString reverse = new ReverseString();
		  assertEquals("ysae si avaj",reverse.reverseString("java is easy"));
	}


}
