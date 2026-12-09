package com.learning;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class ArraysTesting {

	@Test
	void testSortingArray()
	{
		SortingArray sa=new SortingArray();
		int[] actual=sa.sortingArray(new int[] {5, 2, 4, 1, 3});

		assertArrayEquals(new int[] {1, 2, 3, 4, 5}, actual);
	}

}
