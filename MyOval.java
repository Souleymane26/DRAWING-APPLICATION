import java.awt.*;
// Importing AWT package to use Graphics and Color classes
// Graphics is required to draw the line on the screen

/**
 * MyLine is a concrete class that represents a line.
 * It extends the abstract MyShape class and provides
 * a specific implementation of the draw() method.
 */
public class MyLine extends MyShape {

    /**
     * Constructor for MyLine.
     * This constructor passes the coordinates and color
     * to the parent MyShape class using super().
     * x1 starting x-coordinate of the line
     * y1 starting y-coordinate of the line
     * x2 ending x-coordinate of the line
     * y2 ending y-coordinate of the line
     * color: color of the line
     */
    public MyLine(int x1, int y1, int x2, int y2, Color color) {
        super(x1, y1, x2, y2, color);
        // Calls the constructor of MyShape to initialize
        // the common shape properties
    }

    /**
     * Draws the line on the screen.
     * This method overrides the abstract draw() method
     * from the MyShape class.
     * g Graphics object used for drawing
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(color);          // Set the drawing color
        g.drawLine(x1, y1, x2, y2); // Draw the line using start and end points
    }
}
