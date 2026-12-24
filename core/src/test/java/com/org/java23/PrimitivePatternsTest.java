package com.org.java23;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Primitive types in patterns, instanceof and switch: a preview feature since Java 23 and still one in
 * Java 27, so this class only compiles with --enable-preview.
 */
@DisplayName("Primitive patterns (preview since Java 23)")
class PrimitivePatternsTest {

    @Test
    @DisplayName("instanceof with a primitive type unwraps the matching wrapper only")
    void unwrapsTheMatchingWrapper() {
        Object obj = 42;
        if (obj instanceof int i) {
            assertEquals(42, i);
        } else {
            fail("Integer 42 should match int");
        }
        assertFalse(obj instanceof long l);          // the box holds an int, not a long
        assertFalse((Object) "42" instanceof int i); // no parsing
        assertFalse((Object) null instanceof int i); // null never matches
    }

    @Test
    @DisplayName("on a primitive value, instanceof asks whether the conversion loses nothing")
    void checksThatAConversionIsExact() {
        int small = 100;
        int big = 1000;
        assertTrue(small instanceof byte b && b == 100); // fits in a byte: safe to use
        assertFalse(big instanceof byte b);              // (byte) 1000 would silently become -24
        assertTrue(3.0 instanceof int i && i == 3);
        assertFalse(3.5 instanceof int i);
    }

    static String describe(Object obj) {
        return switch (obj) {
            case int i when i < 0 -> "negative int";
            case int i            -> "int " + i;
            case long l           -> "long " + l;
            case double d         -> "double " + d;
            case String s         -> "string " + s;
            default               -> "other";
        };
    }

    @Test
    @DisplayName("switch picks the arm by the primitive type inside the box, and guards work as usual")
    void switchOverObject() {
        assertEquals("negative int", describe(-1));
        assertEquals("int 42", describe(42));
        assertEquals("long 9876543210", describe(9_876_543_210L));
        assertEquals("double 3.14", describe(3.14));
        assertEquals("string x", describe("x"));
        assertEquals("other", describe('x'));
    }

    static String grade(int score) {
        return switch (score) {
            case 100              -> "perfect";
            case int i when i >= 50 -> "pass";
            case int i            -> "fail";
        };
    }

    @Test
    @DisplayName("switch over an int can mix constants, guards and a catch-all pattern without default")
    void switchOverInt() {
        assertEquals("perfect", grade(100));
        assertEquals("pass", grade(50));
        assertEquals("fail", grade(49));
    }
}
