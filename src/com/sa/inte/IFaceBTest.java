package com.sa.inte;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test class for IFaceB.
 */
public class IFaceBTest {
    
    @Test
    public void testIFaceBIsInterface() {
        assertTrue("IFaceB should be a functional interface", IFaceB.class.isInterface());
    }
    
    @Test
    public void testStringReversal() {
        IFaceB impl = (String a) -> new StringBuilder(a).reverse().toString();
        String input = "Hello";
        String expected = "olleH";
        assertEquals("String should be reversed correctly", expected, impl.revStr(input));
    }
    
    @Test
    public void testEmptyStringReversal() {
        IFaceB impl = (String a) -> new StringBuilder(a).reverse().toString();
        assertEquals("Empty string should remain empty", "", impl.revStr(""));
    }
    
    @Test
    public void testSingleCharReversal() {
        IFaceB impl = (String a) -> new StringBuilder(a).reverse().toString();
        assertEquals("Single character should remain same", "a", impl.revStr("a"));
    }
}
