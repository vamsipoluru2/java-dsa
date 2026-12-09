package com.java.learning;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class ShapesTest {
	Shapes shape=new Shapes();

	// assertNotEquals: passes only when the two values differ.
	@Test
	void testComputeSquareArea() {
		assertNotEquals(576,shape.computeSquareArea(24));
	}

	// Same check, with a String message shown on failure.
	@Test
	void testComputeSquareArea_WithMeassage()
	{
		assertNotEquals(576,shape.computeSquareArea(24),"Messagge to dev if testcase fail");
	}
	
	// Same check, with a Supplier message (lazy evaluation).
	// The lambda runs only if the assertion fails, i.e. when both values are equal.
	@Test
	void testComputeSquareArea_WithMeassage_supplier()
	{
 		assertNotEquals(576,shape.computeSquareArea(24),()->"Messagge to dev if testcase fail");
	}
}
