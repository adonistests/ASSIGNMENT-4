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

class PropertyTestStudent {

    @Test
    void testConstructorsAndGetters() {
        Property p1 = new Property();
        assertEquals("", p1.getPropertyName());
        assertEquals("", p1.getCity());
        assertEquals("", p1.getOwner());
        assertEquals(0, p1.getRentAmount());

        Property p2 = new Property("House", "CityA", 1000.0, "OwnerA");
        assertEquals("House", p2.getPropertyName());
        assertEquals("CityA", p2.getCity());
        assertEquals("OwnerA", p2.getOwner());
        assertEquals(1000.0, p2.getRentAmount());

        Plot plot = new Plot(1, 2, 3, 4);
        Property p3 = new Property("Apt", "Metro", 2000.0, "John", plot);
        assertEquals("Apt", p3.getPropertyName());
        assertEquals("Metro", p3.getCity());
        assertEquals("John", p3.getOwner());
        assertEquals(2000.0, p3.getRentAmount());
        assertEquals("1,2,3,4", p3.getPlot().toString());

        Property p4 = new Property(p3);
        assertEquals("Apt", p4.getPropertyName());
        assertEquals("Metro", p4.getCity());
        assertEquals("John", p4.getOwner());
        assertEquals(2000.0, p4.getRentAmount());
    }

    @Test
    void testSetters() {
        Property p = new Property();
        p.setPropertyName("Cabin");
        p.setCity("Hills");
        p.setOwner("Sarah");
        p.setRentAmount(750.0);
        Plot plot = new Plot(0, 0, 5, 5);
        p.setPlot(plot);

        assertEquals("Cabin", p.getPropertyName());
        assertEquals("Hills", p.getCity());
        assertEquals("Sarah", p.getOwner());
        assertEquals(750.0, p.getRentAmount());
        assertEquals("0,0,5,5", p.getPlot().toString());
    }

    @Test
    void testToString() {
        Property p = new Property("Villa", "Oceanview", 3500.0, "Alex");
        assertEquals("Villa,Oceanview,Alex,3500.0", p.toString());
    }
}
