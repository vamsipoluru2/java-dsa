package com.learning;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.learning.dao.JavaCourse;
import com.telusko.service.PurchaseCourse;

class TestPurchaseCourse {

	@Test
	void testproceedWithCourse()
	{
		PurchaseCourse pc=new PurchaseCourse();
		
		// assertTrue passes the test only if the condition is true, otherwise the test fails.
		assertTrue(pc.proceedWithCourse(new JavaCourse()));
	}

	@Test
	void testproceedWithCourseNotPurchased()
	{
		PurchaseCourse pc=new PurchaseCourse();

		// assertFalse passes the test only if the condition is false, otherwise the test fails.
		// The lambda is a Course whose coursePurchased() returns false.
		assertFalse(pc.proceedWithCourse(() -> false));
	}

}
