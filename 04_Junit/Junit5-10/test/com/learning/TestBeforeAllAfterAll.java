package com.learning;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import com.telusko.learning.Shapes;

// By default (Lifecycle.PER_METHOD), JUnit creates a new test object for every @Test method.
// Lifecycle.PER_CLASS creates only one test object and reuses it for all tests in this class.
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class TestBeforeAllAfterAll {

	Shapes shape;

	// With PER_CLASS, the constructor runs only once, before @BeforeAll.
	TestBeforeAllAfterAll()
	{
		System.out.println("Test obj is created before test methods");
	}

	// @BeforeAll runs only once, before all tests in this class.
	//
	// static REQUIRED: PER_METHOD lifecycle (the default, no @TestInstance annotation). JUnit creates a new object for each test, so no object exists when @BeforeAll runs.
	//   A static method belongs to the class, so JUnit can call it without an object.Without static, JUnit throws a JUnitException and the tests do not run.
	//       @BeforeAll
	//       static void beforeAll() { ... }
	// static NOT REQUIRED: PER_CLASS lifecycle (used in this class).JUnit creates one object before @BeforeAll, so it can call a normal method on that object.
	//       @BeforeAll
	//       void beforeAll() { ... }
	// @BeforeEach and @AfterEach are never static. They run on the test object.
	@BeforeAll
	static void beforeAll()
	{
		System.out.println("Before all tests");
	}

	// @BeforeEach runs before every @Test method.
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

	// @AfterEach runs after every @Test method.
	@AfterEach
	void destroy()
	{
		System.out.println("After test");
	}

	// @AfterAll runs only once, after all tests in this class.
	// The same static rule as @BeforeAll applies.
	@AfterAll
	static void afterAll()
	{
		System.out.println("After all tests");
	}

}
