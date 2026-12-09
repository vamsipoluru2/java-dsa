package com.learning;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.Test;

class TestingPerformance {

	// Checks the performance of sortingArray(): it must finish within a time limit.
	@Test
	void testSortingMethod_Performance()
	{
		SortingArray array=new SortingArray();

		int unsorted[]= {2,5,1};

		// assertTimeout() runs the lambda and fails the test if it takes longer than the limit.
		// Duration.ofMillis(10) sets the limit to 10 milliseconds.
		// It waits for the lambda to finish, even after the limit has passed.
		// Use assertTimeoutPreemptively() to stop the lambda as soon as the limit is exceeded.
		assertTimeout(Duration.ofMillis(10), () -> array.sortingArray(unsorted));
	}

}
