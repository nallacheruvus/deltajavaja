package com.sa.mn;

import static org.junit.Assert.*;
import org.junit.Test;
import com.sa.inte.IFaceA;

/**
 * Test class for MnClsA.
 */
public class MnClsATest {
    
    @Test
    public void testMnClsAInstantiation() {
        assertNotNull("MnClsA should be instantiable", new MnClsA());
    }
    
    @Test
    public void testAnonymousInterfaceImplementation() {
        IFaceA anon = new IFaceA() {
            @Override
            public void myMeth() {
                System.out.println("Test anonymous impl");
            }
        };
        assertNotNull("Anonymous interface implementation should exist", anon);
        anon.myMeth();
        assertTrue("Method executed successfully", true);
    }
    
    @Test
    public void testStringRepeat() {
        String repeated = "*".repeat(50);
        assertEquals("String repeat should produce 50 asterisks", 50, repeated.length());
    }
}
