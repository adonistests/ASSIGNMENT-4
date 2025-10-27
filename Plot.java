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

public class Plot {
    private int x;
    private int y;
    private int width;
    private int depth;

    public Plot() {
        this(0, 0, 1, 1);
    }

    public Plot(int x, int y, int width, int depth) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.depth = depth;
    }

    public Plot(Plot otherPlot) {
        this(otherPlot.x, otherPlot.y, otherPlot.width, otherPlot.depth);
    }

    public int getX() { 
    	return x; 
    }
    
    
    public int getY() { 
    	return y;
    }
    
    public int getWidth() { 
    	return width;
    }
    
    public int getDepth() {
    	return depth;
    }

    public void setX(int x) { 
    	this.x = x; 
    }
    
    public void setY(int y) { 
    	this.y = y; 
    }
    
    public void setWidth(int width) {
    	this.width = width; 
    }
    
    public void setDepth(int depth) { 
    	this.depth = depth; 
    }

    public boolean overlaps(Plot plot) {
        if (plot == null) return false;
        boolean xOverlap = x < plot.x + plot.width && x + width > plot.x;
        boolean yOverlap = y < plot.y + plot.depth && y + depth > plot.y;
        return xOverlap && yOverlap;
    }

    public boolean encompasses(Plot plot) {
        if (plot == null) return false;
        return plot.x >= x &&
               plot.y >= y &&
               plot.x + plot.width <= x + width &&
               plot.y + plot.depth <= y + depth;
    }

    public String toString() {
        return x + "," + y + "," + width + "," + depth;
    }
}
