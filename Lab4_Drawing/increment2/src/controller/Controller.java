
package controller;

import java.awt.Color;
import java.io.IOException;

import model.DrawingFacade;
import view.View;

public class Controller {

    private DrawingFacade facade;
    private View view;

    public Controller() {
        facade = new DrawingFacade();
    }

    // Connect view to controller
    public void setView(View view) {
        this.view = view;
    }

 // Get the current drawing
    public se.kau.isgc08.lab4.model.DrawingContainer getDrawing() {
        return facade.getDrawing();
    }

    // Create a new drawing
    public void newDrawing() {
        facade.newDrawing();
    }

    // Add a line
    public void addLine(int x1, int y1, int x2, int y2,
                        int lineWidth, Color lineColor) {
        facade.addLine(x1, y1, x2, y2, lineWidth, lineColor);
    }

    // Add a rectangle
    public void addRect(int x, int y, int width, int height,
                        int lineWidth, Color lineColor, Color areaColor) {
        facade.addRect(x, y, width, height, lineWidth, lineColor, areaColor);
    }

    // Add a circle
    public void addCircle(int x, int y, int width, int height,
                          int lineWidth, Color lineColor, Color areaColor) {
        facade.addCircle(x, y, width, height, lineWidth, lineColor, areaColor);
    }

    // Save drawing
    public void saveDrawing(String fileName) {
        try {
            facade.saveDrawing(fileName);
        } catch (IOException e) {
            view.showError("Could not save drawing.");
        }
    }

    // Load drawing
    public void loadDrawing(String fileName) {
        try {
            facade.loadDrawing(fileName);
        } catch (IOException | ClassNotFoundException e) {
            view.showError("Could not open drawing.");
        }
    }

    // Check if drawing is saved
    public boolean isSaved() {
        return facade.isSaved();
    }
}
