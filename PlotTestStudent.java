/*
 * Class: CMSC203 
 * Instructor:
 * Description: (Give a brief description for each Class)
 * Due: 10/27/2025
 * Platform/compiler:
 * I pledge that I have completed the programming 
assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Adonis Lizama
*/

package application;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PlotTestStudent {

    @Test
    void testConstructorsAndGetters() {
        Plot p1 = new Plot();
        assertEquals(0, p1.getX());
        assertEquals(0, p1.getY());
        assertEquals(1, p1.getWidth());
        assertEquals(1, p1.getDepth());

        Plot p2 = new Plot(2, 3, 5, 6);
        assertEquals(2, p2.getX());
        assertEquals(3, p2.getY());
        assertEquals(5, p2.getWidth());
        assertEquals(6, p2.getDepth());

        Plot p3 = new Plot(p2);
        assertEquals(2, p3.getX());
        assertEquals(3, p3.getY());
        assertEquals(5, p3.getWidth());
        assertEquals(6, p3.getDepth());
    }

    @Test
    void testSetters() {
        Plot p = new Plot();
        p.setX(5);
        p.setY(6);
        p.setWidth(7);
        p.setDepth(8);
        assertEquals(5, p.getX());
        assertEquals(6, p.getY());
        assertEquals(7, p.getWidth());
        assertEquals(8, p.getDepth());
    }

    @Test
    void testOverlapsAndEncompasses() {
        Plot p1 = new Plot(0, 0, 10, 10);
        Plot p2 = new Plot(5, 5, 4, 4);
        Plot p3 = new Plot(11, 11, 2, 2);

        assertTrue(p1.overlaps(p2));
        assertFalse(p1.overlaps(p3));
        assertTrue(p1.encompasses(p2));
        assertFalse(p2.encompasses(p1));
    }

    @Test
    void testToString() {
        Plot p = new Plot(1, 2, 3, 4);
        assertEquals("1,2,3,4", p.toString());
    }
}
