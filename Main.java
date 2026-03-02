import javax.swing.*;
// Importing Swing components such as JPanel

import java.awt.*;
// Importing AWT classes for Graphics and Color

import java.awt.event.*;
// Importing event handling classes for mouse interaction

import java.util.ArrayList;
// Importing ArrayList to store multiple shapes

/**
 * DrawingPanel is the main panel where all shapes are drawn.
 * It handles mouse events so the user can draw shapes
 * by clicking and dragging the mouse.
 */
public class DrawingPanel extends JPanel implements MouseListener, MouseMotionListener {

    // Variables to store the starting and ending mouse coordinates
    int x1, y1, x2, y2;

    // Stores the currently selected shape type
    // Default shape is Line
    String currentShape = "Line";

    // Stores the currently selected drawing color
    Color currentColor = Color.BLACK;

    // ArrayList to store all shapes drawn by the user
    ArrayList<MyShape> shapes = new ArrayList<>();

    /**
     * Constructor for DrawingPanel.
     * Sets up mouse listeners and the panel background color.
     */
    public DrawingPanel() {
        addMouseListener(this);        // Enables mouse click events
        addMouseMotionListener(this);  // Enables mouse drag events
        setBackground(Color.WHITE);    // Sets drawing background to white
    }

    /**
     * Updates the current shape type based on user selection.
     * s the name of the selected shape
     */
    public void setCurrentShape(String s) {
        currentShape = s;
    }

    /**
     * Updates the current drawing color.
     * c the selected color
     */
    public void setCurrentColor(Color c) {
        currentColor = c;
    }

    /**
     * Clears all shapes from the panel.
     * After clearing, repaint() is called to refresh the screen.
     */
    public void clearShapes() {
        shapes.clear(); // Remove all stored shapes
        repaint();      // Redraw the panel
    }

    /**
     * Paints all shapes stored in the ArrayList.
     * This method is automatically called when repaint() is used.
     * g Graphics object used for drawing
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g); // Clears the panel before repainting

        // Draw each shape stored in the list
        for (MyShape s : shapes) {
            s.draw(g);
        }
    }

    /**
     * Called when the mouse button is pressed.
     * Stores the starting coordinates of the shape.
     *e MouseEvent containing mouse position
     */
    @Override
    public void mousePressed(MouseEvent e) {
        x1 = e.getX();
        y1 = e.getY();
    }

    /**
     * Called when the mouse button is released.
     * Stores the ending coordinates, creates the shape,
     * adds it to the list, and repaints the panel.
     * e MouseEvent containing mouse position
     */
    @Override
    public void mouseReleased(MouseEvent e) {
        x2 = e.getX();
        y2 = e.getY();

        // Create a new shape and add it to the list
        shapes.add(makeShape());

        repaint(); // Refresh the panel to display the new shape
    }

    /**
     * Creates and returns the correct shape object
     * based on the user's current shape selection.
     *a MyShape object (Line, Rectangle, or Oval)
     */
    public MyShape makeShape() {

        if (currentShape.equals("Rectangle"))
            return new MyRectangle(x1, y1, x2, y2, currentColor);

        if (currentShape.equals("Oval"))
            return new MyOval(x1, y1, x2, y2, currentColor);

        // Default shape is a line
        return new MyLine(x1, y1, x2, y2, currentColor);
    }

    // Unused MouseMotionListener and MouseListener methods
    // These must be included because the interfaces are implemented

    @Override
    public void mouseDragged(MouseEvent e) {}

    @Override
    public void mouseMoved(MouseEvent e) {}

    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}
}

