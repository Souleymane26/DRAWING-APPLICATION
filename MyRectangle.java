import java.awt.*;
// Importing AWT package to use Graphics and Color classes

/**
 * MyOval is a concrete shape class that represents an oval.
 * It extends the abstract MyShape class and implements
 * its own version of the draw() method.
 */
public class MyOval extends MyShape {

    /**
     * Constructor for MyOval.
     * Initializes the oval's coordinates and color by
     * calling the parent class (MyShape) constructor.
     * x1 first x-coordinate
     * y1 first y-coordinate
     * x2 second x-coordinate
     * y2 second y-coordinate
     * color: color of the oval
     */
    public MyOval(int x1, int y1, int x2, int y2, Color color) {
        super(x1, y1, x2, y2, color);
        // Calls the MyShape constructor to store shared values
    }

    /**
     * Draws the oval on the screen.
     * The top-left corner, width, and height are calculated
     * so the oval is drawn correctly no matter how the
     * mouse is dragged.
     * g Graphics object used for drawing
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(color); // Set the drawing color

        // Calculate the top-left corner of the oval
        int x = Math.min(x1, x2);
        int y = Math.min(y1, y2);

        // Calculate width and height of the oval
        // Math.abs ensures positive dimensions
        int width = Math.abs(x2 - x1);
        int height = Math.abs(y2 - y1);

        // Draw the oval using calculated values
        g.drawOval(x, y, width, height);
    }
}

