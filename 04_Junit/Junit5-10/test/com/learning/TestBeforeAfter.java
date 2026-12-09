 package com.learning;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.telusko.learning.Shapes;

class TestBeforeAfter {

	Shapes shape;

	// @BeforeEach runs before every @Test method, so each test gets a new Shapes object.
	@BeforeEach
	void init()
	{
		shape=new Shapes();
		System.out.println("Before test");
	}

	// The name says square, but the body tests computeCircleArea(), as in the video.
	@Test
	void testComputeSquareArea()
	{
		assertEquals(78.5, shape.computeCircleArea(5));
		System.out.println("Actual test running");
	}

	@Test
	void testComputeCircleArea()
	{
		assertEquals(78.5, shape.computeCircleArea(5));
		System.out.println("Actual test running");
	}

	// @AfterEach runs after every @Test method, even when the test fails.
	@AfterEach
	void destroy()
	{
		System.out.println("After test");
	}

}
