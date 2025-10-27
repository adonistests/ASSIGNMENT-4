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

public class ManagementCompany {
    private String name;
    private String taxId;
    private double mgmFeePercent;

    
    public static final int MAX_PROPERTY = 5;  
    public static final int MGMT_WIDTH = 10;
    public static final int MGMT_DEPTH = 10;

    
    private Property[] properties; 
    private Plot plot;
    private int numberOfProperties;

    
    public ManagementCompany() {
        this("", "", 0);
    }

    
    public ManagementCompany(int max) {
        properties = new Property[max];
        plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
        numberOfProperties = 0;
    }

    
    public ManagementCompany(String name, String taxId, double mgmFeePercent) {
        this.name = name;
        this.taxId = taxId;
        this.mgmFeePercent = mgmFeePercent;
        this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
        this.properties = new Property[MAX_PROPERTY];
        this.numberOfProperties = 0;
    }

    
    public ManagementCompany(String name, String taxId, double mgmFeePercent,
                             int x, int y, int width, int depth) {
        this.name = name;
        this.taxId = taxId;
        this.mgmFeePercent = mgmFeePercent;
        this.plot = new Plot(x, y, width, depth);
        this.properties = new Property[MAX_PROPERTY];
        this.numberOfProperties = 0;
    }

    
    public ManagementCompany(ManagementCompany otherCompany) {
        this(otherCompany.name, otherCompany.taxId, otherCompany.mgmFeePercent,
             otherCompany.plot.getX(), otherCompany.plot.getY(),
             otherCompany.plot.getWidth(), otherCompany.plot.getDepth());

        for (int i = 0; i < otherCompany.numberOfProperties; i++) {
            this.properties[i] = new Property(otherCompany.properties[i]);
        }
        this.numberOfProperties = otherCompany.numberOfProperties;
    }

    
    
    public String getName() {
    	return name; 
    
    }
    public String getTaxId() { 
    	return taxId; 
    }
    
    public double getMgmFeePercent() { 
    	return mgmFeePercent;
    }
    
    public Plot getPlot() { 
    	return new Plot(plot); 
    } 

    
    public int addProperty(Property property) {
        if (isPropertiesFull()) 
        	return -1;
        if (property == null) 
        	return -2;
        if (!plot.encompasses(property.getPlot())) 
        	return -3;

        for (int i = 0; i < numberOfProperties; i++) {
            if (properties[i].getPlot().overlaps(property.getPlot())) 
            	return -4;
        }

        properties[numberOfProperties] = new Property(property);
        numberOfProperties++;
        return numberOfProperties - 1;
    }

    public int addProperty(String name, String city, double rent, String owner) {
        return addProperty(new Property(name, city, rent, owner));
    }

    public int addProperty(String name, String city, double rent, String owner,
                           int x, int y, int width, int depth) {
        return addProperty(new Property(name, city, rent, owner, new Plot(x, y, width, depth)));
    }

    public double getTotalRent() {
        double total = 0;
        for (int i = 0; i < numberOfProperties; i++) {
            total += properties[i].getRentAmount();
        }
        return total;
    }

    public Property getHighestRentProperty() {
        if (numberOfProperties == 0) return null;
        Property highest = properties[0];
        for (int i = 1; i < numberOfProperties; i++) {
            if (properties[i].getRentAmount() > highest.getRentAmount()) {
                highest = properties[i];
            }
        }
        return highest;
    }

    public void removeLastProperty() {
        if (numberOfProperties > 0) {
            properties[numberOfProperties - 1] = null;
            numberOfProperties--;
        }
    }

    public boolean isPropertiesFull() {
        return numberOfProperties >= MAX_PROPERTY;
    }

    public int getPropertiesCount() {
        return numberOfProperties;
    }

    public boolean isMangementFeeValid() {
        return mgmFeePercent >= 0 && mgmFeePercent <= 100;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("List of the properties for ").append(name)
          .append(", taxID: ").append(taxId).append("\n");
        sb.append("______________________________________________________\n");

        for (int i = 0; i < numberOfProperties; i++) {
            sb.append(properties[i].toString()).append("\n");
        }

        sb.append("______________________________________________________\n\n");
        sb.append(" total management Fee: ")
          .append(String.format("%.2f", getTotalRent() * (mgmFeePercent / 100)));

        return sb.toString();
    }
}
