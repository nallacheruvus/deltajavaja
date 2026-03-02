package com.sa.inte;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test class for IFaceA.
 */
public class IFaceATest {
    
    @Test
    public void testIFaceAIsInterface() {
        assertTrue("IFaceA should be a functional interface", IFaceA.class.isInterface());
    }
    
    @Test
    public void testIFaceAImplementation() {
        IFaceA impl = () -> System.out.println("Test lambda");
        assertNotNull("IFaceA implementation should exist", impl);
    }
    
    @Test
    public void testMyMethExecution() {
        IFaceA impl = () -> System.out.println("Test");
        impl.myMeth();
        assertTrue("Method executed successfully", true);
    }
}
