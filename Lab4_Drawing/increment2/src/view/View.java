
package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JFileChooser;
import javax.swing.JButton;
import javax.swing.JColorChooser;

import controller.Controller;
import se.kau.isgc08.lab4.view.DrawingPanel;

public class View extends JFrame {

    private Controller controller;
    private DrawingPanel drawingPanel;
    private JComboBox<String> shapeSelector;
    private JComboBox<Integer> lineWidthSelector;
    private Color selectedLineColor = Color.BLACK;
    private Color selectedAreaColor = Color.WHITE;

    public View() {

        setTitle("Drawing Program");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create file menu
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem openItem = new JMenuItem("Open");

        fileMenu.add(saveItem);
        fileMenu.add(openItem);
        menuBar.add(fileMenu);

        setJMenuBar(menuBar);

        // Create shape selection menu
        JPanel toolPanel = new JPanel();

        String[] shapes = {"Line", "Rectangle", "Circle"};
        shapeSelector = new JComboBox<>(shapes);
        toolPanel.add(shapeSelector);

        // Create line width selection menu
        Integer[] lineWidths = {1, 2, 3, 5, 8, 10};
        lineWidthSelector = new JComboBox<>(lineWidths);
        toolPanel.add(lineWidthSelector);

        // Create line color selection button
        JButton colorButton = new JButton("Line Color");
        toolPanel.add(colorButton);

        colorButton.addActionListener(e -> {
            Color color = JColorChooser.showDialog(
                    this, "Choose Line Color", selectedLineColor);

            if (color != null) {
                selectedLineColor = color;
            }
        });
        
     // Create fill color selection button
        JButton fillColorButton = new JButton("Fill Color");
        toolPanel.add(fillColorButton);

        fillColorButton.addActionListener(e -> {
            Color color = JColorChooser.showDialog(
                    this, "Choose Fill Color", selectedAreaColor);

            if (color != null) {
                selectedAreaColor = color;
            }
        });

        add(toolPanel, BorderLayout.NORTH);

        // Connect menu items to actions
        saveItem.addActionListener(e -> showSaveDialog());
        openItem.addActionListener(e -> showOpenDialog());
    }

    // Connect view to controller
    public void setController(Controller controller) {
        this.controller = controller;
    }

    // Display the drawing and handle mouse input
    public void displayDrawing() {

        drawingPanel = new DrawingPanel(controller.getDrawing());

        drawingPanel.addMouseListener(new MouseAdapter() {

            private int startX;
            private int startY;

            // Store the starting position
            @Override
            public void mousePressed(MouseEvent e) {
                startX = e.getX();
                startY = e.getY();
            }

            // Create the selected shape
            @Override
            public void mouseReleased(MouseEvent e) {

                int endX = e.getX();
                int endY = e.getY();

                int lineWidth =
                        (Integer) lineWidthSelector.getSelectedItem();

                String selectedShape =
                        (String) shapeSelector.getSelectedItem();

                if ("Line".equals(selectedShape)) {

                    controller.addLine(startX, startY, endX, endY,
                            lineWidth, selectedLineColor);

                } else if ("Rectangle".equals(selectedShape)) {

                    controller.addRect(
                            Math.min(startX, endX),
                            Math.min(startY, endY),
                            Math.abs(endX - startX),
                            Math.abs(endY - startY),
                            lineWidth, selectedLineColor, selectedAreaColor);

                } else if ("Circle".equals(selectedShape)) {

                    controller.addCircle(
                            Math.min(startX, endX),
                            Math.min(startY, endY),
                            Math.abs(endX - startX),
                            Math.abs(endY - startY),
                            lineWidth, selectedLineColor, selectedAreaColor);
                }

                drawingPanel.repaint();
            }
        });

        add(drawingPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    // Refresh the drawing
    public void refreshDrawing() {
        repaint();
    }

    // Show an error message
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    // Show dialog to save a drawing
    public void showSaveDialog() {

        JFileChooser fileChooser = new JFileChooser();

        int result = fileChooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            String fileName =
                    fileChooser.getSelectedFile().getAbsolutePath();

            controller.saveDrawing(fileName);
        }
    }

    // Show dialog to open a drawing
    public void showOpenDialog() {

        JFileChooser fileChooser = new JFileChooser();

        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            String fileName =
                    fileChooser.getSelectedFile().getAbsolutePath();

            controller.loadDrawing(fileName);
            drawingPanel.setDc(controller.getDrawing());
            drawingPanel.repaint();
        }
    }
}
