import javax.swing.*;
// Importing Swing components such as JFrame, JPanel, JButton, JComboBox, and JColorChooser

import java.awt.*;
// Importing AWT classes for layout management and colors

/**
 * DrawingApp is the main application window.
 * It sets up the frame, control panel, and drawing panel.
 * This class serves as the starting point of the program.
 */
public class DrawingApp extends JFrame {

    /**
     * Constructor for DrawingApp.
     * Initializes the window, creates GUI components,
     * and arranges them using a layout manager.
     */
    public DrawingApp() {

        // Set the title shown on the window
        setTitle("Simple Drawing Application");

        // Set the size of the application window
        setSize(800, 600);

        // Close the program when the window is closed
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create the drawing panel where shapes will be drawn
        DrawingPanel drawingPanel = new DrawingPanel();

        // Create a panel to hold control components (buttons and dropdown)
        JPanel controlPanel = new JPanel();

        /**
         * Create a drop-down menu for shape selection.
         * The selected shape is sent to the DrawingPanel.
         */
        String[] shapes = {"Line", "Rectangle", "Oval"};
        JComboBox<String> shapeBox = new JComboBox<>(shapes);

        // Update the current shape when the user selects a new option
        shapeBox.addActionListener(e ->
                drawingPanel.setCurrentShape((String) shapeBox.getSelectedItem()));

        /**
         * Create a button that allows the user to choose a color.
         * JColorChooser opens a dialog for color selection.
         */
        JButton colorButton = new JButton("Color");
        colorButton.addActionListener(e -> {
            Color c = JColorChooser.showDialog(
                    null, "Choose Color", Color.BLACK);

            // Only update the color if the user selected one
            if (c != null)
                drawingPanel.setCurrentColor(c);
        });

        /**
         * Create a button to clear all drawn shapes.
         * Calls the clearShapes() method in DrawingPanel.
         */
        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e ->
                drawingPanel.clearShapes());

        // Add controls to the control panel
        controlPanel.add(shapeBox);
        controlPanel.add(colorButton);
        controlPanel.add(clearButton);

        // Add panels to the frame using BorderLayout
        add(controlPanel, BorderLayout.NORTH);   // Controls at the top
        add(drawingPanel, BorderLayout.CENTER);  // Drawing area in center
    }

    /**
     * Main method – program execution starts here.
     * SwingUtilities.invokeLater ensures that the GUI
     * is created on the Event Dispatch Thread.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new DrawingApp().setVisible(true));
    }
}
