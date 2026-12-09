package com.java.learning;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ShapesTest {

	Shapes shape = new Shapes();

	@Test
	void testcomputeSquareArea() {
		assertEquals(576, shape.computeSquareArea(24));
	}

	@Test
	void testcomputeCircleArea() {
		assertEquals(78.5, shape.computeCircleArea(5), 0.0001, "Area of circle is incorrect");
	}
}
