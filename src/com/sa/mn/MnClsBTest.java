package com.sa.mn;

import static org.junit.Assert.*;
import org.junit.Test;
import com.sa.inte.IFaceA;
import com.sa.inte.IFaceB;
import com.sa.inte.IFaceC;

/**
 * Test class for MnClsB.
 */
public class MnClsBTest {
    
    @Test
    public void testMnClsBInstantiation() {
        assertNotNull("MnClsB should be instantiable", new MnClsB());
    }
    
    @Test
    public void testLambdaIFaceA() {
        IFaceA fab = () -> System.out.println("Lambda test");
        assertNotNull("Lambda implementation of IFaceA should exist", fab);
        fab.myMeth();
        assertTrue("Method executed successfully", true);
    }
    
    @Test
    public void testStringReversal() {
        IFaceB fabc = (String a) -> {
            return new StringBuilder(a).reverse().toString();
        };
        String input = "Hello";
        String expected = "olleH";
        assertEquals("String reversal should work correctly", expected, fabc.revStr(input));
    }
    
    @Test
    public void testSqrtLambda() {
        IFaceC fc = (int a) -> Math.sqrt(a);
        double result = fc.retRoot(4);
        assertEquals("Sqrt of 4 should be 2", 2.0, result, 0.0);
    }
}
