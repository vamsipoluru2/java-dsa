package com.learning;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TestException {

	// Checks that sortingArray() throws NullPointerException, using try/catch and fail().
	// The test passes only if the exception is thrown.
	@Test
	void testSortingArray_Exception()
	{
		try
		{
			SortingArray array=new SortingArray();
			// This is a valid array, so no exception is thrown and the test fails.
			// Change it to null to make the test pass.
			int unsorted[]= {2,5,3};
			// Arrays.sort() inside this method throws NullPointerException for a null array.
			int sortedArray[]=array.sortingArray(unsorted);
			for(int elem:sortedArray)
			{
				System.out.print(elem);
			}
			System.out.println("Statements below exception");
			// Reached only when no exception was thrown. fail() marks the test as failed.
			fail();
		}
		catch(NullPointerException e)
		{
			// The expected exception was thrown, so the test passes.
			System.out.println("Exception generated");
		}
	}

	// The same check using assertThrows() and a lambda expression, without try/catch or fail().
	// assertThrows() runs the lambda and passes only if it throws NullPointerException.
	//
	// @Test
	// void testSortingArray_AssertThrows()
	// {
	//     SortingArray array=new SortingArray();
	//     assertThrows(NullPointerException.class, () -> array.sortingArray(null));
	// }

}
