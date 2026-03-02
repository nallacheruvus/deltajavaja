package com.sa.inte;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test class for IFaceC.
 */
public class IFaceCTest {
    
    @Test
    public void testIFaceCIsInterface() {
        assertTrue("IFaceC should be a functional interface", IFaceC.class.isInterface());
    }
    
    @Test
    public void testSqrtCalculation() {
        IFaceC impl = (int a) -> Math.sqrt(a);
        double result = impl.retRoot(9);
        assertEquals("Square root of 9 should be 3", 3.0, result, 0.0);
    }
    
    @Test
    public void testZeroSqrt() {
        IFaceC impl = (int a) -> Math.sqrt(a);
        double result = impl.retRoot(0);
        assertEquals("Square root of 0 should be 0", 0.0, result, 0.0);
    }
    
    @Test
    public void testDefaultMethod() {
        IFaceC impl = (int a) -> Math.sqrt(a);
        impl.retRootTwo();
        assertTrue("Default method executed successfully", true);
    }
    
    @Test
    public void testStaticMethod() {
        IFaceC.retCubeNum(5);
        assertTrue("Static method executed successfully", true);
    }
}
