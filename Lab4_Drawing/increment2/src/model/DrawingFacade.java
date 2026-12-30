
package model;

import java.awt.Color;
import java.io.IOException;

import se.kau.isgc08.lab4.model.DrawingContainer;

public class DrawingFacade {

    private DrawingModel model;

    // Create the drawing model
    public DrawingFacade() {
        model = new DrawingModel();
    }

    // Get the current drawing
    public DrawingContainer getDrawing() {
        return model.getDrawing();
    }

    // Add a line to the drawing
    public void addLine(int x1, int y1, int x2, int y2,
                        int lineWidth, Color lineColor) {
        model.addLine(x1, y1, x2, y2, lineWidth, lineColor);
    }

    // Add a rectangle to the drawing
    public void addRect(int x, int y, int width, int height,
                        int lineWidth, Color lineColor, Color areaColor) {
        model.addRect(x, y, width, height, lineWidth, lineColor, areaColor);
    }

    // Add a circle to the drawing
    public void addCircle(int x, int y, int width, int height,
                          int lineWidth, Color lineColor, Color areaColor) {
        model.addCircle(x, y, width, height, lineWidth, lineColor, areaColor);
    }

    // Create a new empty drawing
    public void newDrawing() {
        model.newDrawing();
    }

    // Check if the drawing is saved
    public boolean isSaved() {
        return model.isSaved();
    }

    // Save the drawing to a file
    public void saveDrawing(String fileName) throws IOException {
        model.saveDrawing(fileName);
    }

    // Load a drawing from a file
    public void loadDrawing(String fileName)
            throws IOException, ClassNotFoundException {
        model.loadDrawing(fileName);
    }
}
