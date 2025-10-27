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

public class Property {
    private String propertyName;
    private String city;
    private String owner;
    private double rentAmount;
    private Plot plot;

    public Property() {
        this("", "", 0, "", new Plot());
    }

    public Property(String propertyName, String city, double rentAmount, String owner) {
        this(propertyName, city, rentAmount, owner, new Plot());
    }

    public Property(String propertyName, String city, double rentAmount, String owner, Plot plot) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
        this.plot = new Plot(plot);
    }

    public Property(Property otherProperty) {
        this(otherProperty.propertyName, otherProperty.city, otherProperty.rentAmount, otherProperty.owner, new Plot(otherProperty.plot));
    }

    public Property(String propertyName, String city, double rent, String owner, int x, int y, int width, int depth) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rent;
        this.owner = owner;
        this.plot = new Plot(x, y, width, depth);
    }
    
    public String getPropertyName() { 
    	return propertyName; 
    }
    
    public String getCity() { 
    	return city; 
    }
    
    public String getOwner() { 
    	return owner; 
    }
    
    public double getRentAmount() { 
    	return rentAmount; 
    }
    
    public Plot getPlot() { 
    	return new Plot(plot); 
    }

    public void setPropertyName(String propertyName) { 
    	this.propertyName = propertyName; 
    }
    
    public void setCity(String city) { 
    	this.city = city; 
    }
    
    public void setOwner(String owner) { 
    	this.owner = owner; 
    }
    
    public void setRentAmount(double rentAmount) { 
    	this.rentAmount = rentAmount; 
    }
    
    public void setPlot(Plot plot) { 
    	this.plot = new Plot(plot);
    }

    public String toString() {
        return propertyName + "," + city + "," + owner + "," + rentAmount;
    }
}
