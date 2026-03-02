package com.sa.inte;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;

/**
 * Test class for NoteBooks.
 */
public class NoteBooksTest {
    private NoteBooks notebook;
    
    @Before
    public void setUp() {
        notebook = new NoteBooks(101, "Test Notebook");
    }
    
    @Test
    public void testNoteBooksConstructor() {
        assertNotNull("NoteBooks should be instantiable", notebook);
    }
    
    @Test
    public void testDefaultConstructor() {
        NoteBooks nb = new NoteBooks();
        assertNotNull("Default constructor should work", nb);
    }
    
    @Test
    public void testGetSetId() {
        notebook.setId(202);
        assertEquals("ID should be set and retrieved correctly", 202, notebook.getId());
    }
    
    @Test
    public void testGetSetName() {
        notebook.setName("Updated Notebook");
        assertEquals("Name should be set and retrieved correctly", "Updated Notebook", notebook.getName());
    }
    
    @Test
    public void testToString() {
        String str = notebook.toString();
        assertNotNull("ToString should not be null", str);
        assertTrue("ToString should contain class name", str.contains("NoteBooks"));
        assertTrue("ToString should contain id", str.contains("101"));
        assertTrue("ToString should contain name", str.contains("Test Notebook"));
    }
    
    @Test
    public void testConstructorWithParams() {
        NoteBooks nb = new NoteBooks(555, "Ruled Notebook");
        assertEquals("ID should match", 555, nb.getId());
        assertEquals("Name should match", "Ruled Notebook", nb.getName());
    }
}
