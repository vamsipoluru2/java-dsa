package com.java.learning;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TestTrail {

    // Basic assertion: assertEquals(expected, actual).
    // Passes when both values are equal.
    @Test
    void test() {
        assertEquals(6, 6);
    }

    // Tests a real method: the expected value is compared with the method's result.
    // No custom message, so a failure shows only the default "expected/but was" text.
    @Test
    void testcomputeSquareArea() {
        Shapes shape = new Shapes();
        assertEquals(576, shape.computeSquareArea(24));
    }

    // Assertion with a String message, shown when the test fails.
    // The message expression is evaluated every time, even when the test passes.
    // This costs little for a literal, but more for a concatenated or computed message.
    // Note: despite the name, this calls computeSquareArea, not a circle method.
    
    @Test
    void testcomputeCircleArea() {
        Shapes shape = new Shapes();
        assertEquals(576, shape.computeSquareArea(24),"Area Of The Circle is Wrong");
    }

    // Assertion with a Supplier<String> message (lambda).
    // The message is built only if the assertion fails, which saves work
    // when the message is expensive to create.
    // Evaluation will only be done when the assertion fails (lazy evaluation).
    // When the test passes, the lambda is never called.

    @Test
    void testcomputeCircleArea_supplier() {
        Shapes shape = new Shapes();
        assertEquals(576, shape.computeSquareArea(24),()->"Area Of The Circle is Wrong");
    }
}
