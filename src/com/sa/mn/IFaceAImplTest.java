package com.sa.mn;

import static org.junit.Assert.*;
import org.junit.Test;
import com.sa.inte.IFaceA;

/**
 * Test class for IFaceAImpl.
 */
public class IFaceAImplTest {
    
    @Test
    public void testInterfaceImplementation() {
        IFaceAImpl impl = new IFaceAImpl();
        assertNotNull("IFaceAImpl should be instantiable", impl);
    }
    
    @Test
    public void testMyMethExecution() {
        IFaceA impl = new IFaceAImpl();
        // Method should execute without throwing exception
        impl.myMeth();
        assertTrue("Method executed successfully", true);
    }
    
    @Test
    public void testImplementsIFaceA() {
        IFaceAImpl impl = new IFaceAImpl();
        assertTrue("IFaceAImpl should implement IFaceA", impl instanceof IFaceA);
    }
}
