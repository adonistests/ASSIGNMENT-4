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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ManagementCompanyTestStudent {

    ManagementCompany mc;
    Property p1, p2, p3, p4, p5, p6;

    @BeforeEach
    void setup() {
        mc = new ManagementCompany("TestCompany", "12345", 10);

        p1 = new Property("P1", "CityA", 1000, "Owner1", 0,0,2,2);
        p2 = new Property("P2", "CityB", 2000, "Owner2", 3,0,2,2);
        p3 = new Property("P3", "CityC", 1500, "Owner3", 6,0,2,2);
        p4 = new Property("P4", "CityD", 1800, "Owner4", 0,3,2,2);
        p5 = new Property("P5", "CityE", 1200, "Owner5", 3,3,2,2);
        p6 = new Property("P6", "CityF", 2200, "Owner6", 6,3,2,2);
    }

    @Test
    void testAddPropertyAndCount() {
        assertEquals(0, mc.getPropertiesCount());
        assertEquals(0, mc.addProperty(p1));
        assertEquals(1, mc.addProperty(p2));
        assertEquals(2, mc.addProperty(p3));
        assertEquals(3, mc.addProperty(p4));
        assertEquals(4, mc.addProperty(p5));

        assertTrue(mc.isPropertiesFull());
        assertEquals(-1, mc.addProperty(p6)); // array full
        assertEquals(5, mc.getPropertiesCount());
    }

    @Test
    void testAddPropertyEdgeCases() {
        Plot outsidePlot = new Plot(20,20,2,2);
        Property outside = new Property("Outside", "CityX", 500, "OwnerX", outsidePlot);
        assertEquals(-3, mc.addProperty(outside));

        Property overlap = new Property("Overlap", "CityY", 600, "OwnerY", p1.getPlot());
        assertEquals(-4, mc.addProperty(overlap));

        assertEquals(-2, mc.addProperty((Property)null));
    }

    @Test
    void testTotalRentAndHighestRent() {
        mc.addProperty(p1);
        mc.addProperty(p2);
        mc.addProperty(p3);
        mc.addProperty(p4);

        assertEquals(1000+2000+1500+1800, mc.getTotalRent());
        assertEquals("P2", mc.getHighestRentProperty().getPropertyName());
    }

    @Test
    void testRemoveLastProperty() {
        mc.addProperty(p1);
        mc.addProperty(p2);
        mc.addProperty(p3);

        assertEquals(3, mc.getPropertiesCount());
        mc.removeLastProperty();
        assertEquals(2, mc.getPropertiesCount());
        assertEquals("P2", mc.getHighestRentProperty().getPropertyName());
    }

    @Test
    void testConstructorsAndPlot() {
        ManagementCompany mc2 = new ManagementCompany();
        assertEquals("", mc2.getName());
        assertEquals("", mc2.getTaxId());
        assertEquals(0, mc2.getMgmFeePercent());
        assertNotNull(mc2.getPlot());

        ManagementCompany mc3 = new ManagementCompany("C", "T", 5, 1, 2, 10, 10);
        assertEquals(1, mc3.getPlot().getX());
        assertEquals(2, mc3.getPlot().getY());
        assertEquals(10, mc3.getPlot().getWidth());
        assertEquals(10, mc3.getPlot().getDepth());
    }

    @Test
    void testIsManagementFeeValid() {
        assertTrue(mc.isMangementFeeValid());

        ManagementCompany badFee = new ManagementCompany("Bad", "X", 120);
        assertFalse(badFee.isMangementFeeValid());
    }
}
