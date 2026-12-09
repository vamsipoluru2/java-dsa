package com.java.learning;

import static org.junit.Assert.*;

import org.junit.Test;

public class CalcTest {

	@Test
	public void test() {
		Calc calc = new Calc();
		int result = calc.divide(10, 5);
		assertEquals(2, result);
	}

}
