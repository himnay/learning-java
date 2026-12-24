package com.org.java21;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Math.clamp (Java 21)")
class MathClampTest {

    @Test
    @DisplayName("clamp keeps a value inside [min, max]")
    void clampInt() {
        assertEquals(5,  Math.clamp(5,  1, 10));
        assertEquals(1,  Math.clamp(-5, 1, 10));
        assertEquals(10, Math.clamp(15, 1, 10));
    }

    @Test
    @DisplayName("clamp also works for long and double")
    void clampLongAndDouble() {
        assertEquals(200L, Math.clamp(300L, 0L, 200L));
        assertEquals(0.0,  Math.clamp(-0.5, 0.0, 1.0));
    }

    @Test
    @DisplayName("clamp rejects min > max")
    void clampRejectsAnEmptyRange() {
        assertThrows(IllegalArgumentException.class, () -> Math.clamp(5, 10, 1));
    }
}
