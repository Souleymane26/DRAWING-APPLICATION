import java.awt.*;
// Importing AWT package to use Graphics and Color classes

/**
 * MyRectangle is a concrete shape class that represents a rectangle.
 * It extends the MyShape abstract class and provides its own
 * implementation of the draw() method.
 */
public class MyRectangle extends MyShape {

    /**
     * Constructor for MyRectangle.
     * Initializes the rectangle's coordinates and color
     * by calling the constructor of the MyShape parent class.
     *
     * x1 first x-coordinate
     * y1 first y-coordinate
     * x2 second x-coordinate
     * y2 second y-coordinate
     * color: color of the rectangle
     */
    public MyRectangle(int x1, int y1, int x2, int y2, Color color) {
        super(x1, y1, x2, y2, color);
        // Uses super() to reuse initialization code from MyShape
    }

    /**
     * Draws the rectangle on the screen.
     * This method calculates the top-left corner, width,
     * and height so the rectangle is drawn correctly
     * regardless of the direction the mouse is dragged.
     *
     * g Graphics object used for drawing
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(color); // Set the color for the rectangle

        // Determine the top-left corner of the rectangle
        // Math.min ensures the rectangle starts at the correct position
        int x = Math.min(x1, x2);
        int y = Math.min(y1, y2);

        // Calculate width and height of the rectangle
        // Math.abs ensures positive values even if dragged backwards
        int width = Math.abs(x2 - x1);
        int height = Math.abs(y2 - y1);

        // Draw the rectangle using calculated values
        g.drawRect(x, y, width, height);
    }
}

