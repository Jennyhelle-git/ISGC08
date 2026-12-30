
package model;

import se.kau.isgc08.lab4.model.DrawingContainer;
import se.kau.isgc08.lab4.view.DrawingUtil;

import java.awt.Color;
import se.kau.isgc08.lab4.model.Line;
import se.kau.isgc08.lab4.model.Rect;
import se.kau.isgc08.lab4.model.Circle;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class DrawingModel {

    private DrawingContainer drawing;
    private DrawingUtil drawingUtil;
    private boolean isSaved;

    // Create a new drawing model
    public DrawingModel() {
        drawingUtil = new DrawingUtil();
        drawing = new DrawingContainer();
        isSaved = true;
    }

    // Get the current drawing
    public DrawingContainer getDrawing() {
        return drawing;
    }

    // Add a line to the drawing
    public void addLine(int x1, int y1, int x2, int y2,
                        int lineWidth, Color lineColor) {

        Line line = new Line(drawingUtil, x1, y1, x2, y2,
                lineWidth, lineColor);

        drawing.add(line);
        isSaved = false;
    }

    // Add a rectangle to the drawing
    public void addRect(int x, int y, int width, int height,
                        int lineWidth, Color lineColor, Color areaColor) {

        Rect rect = new Rect(drawingUtil, x, y, width, height,
                lineWidth, lineColor, areaColor);

        drawing.add(rect);
        isSaved = false;
    }

    // Add a circle to the drawing
    public void addCircle(int x, int y, int width, int height,
                          int lineWidth, Color lineColor, Color areaColor) {

        Circle circle = new Circle(drawingUtil, x, y, width, height,
                lineWidth, lineColor, areaColor);

        drawing.add(circle);
        isSaved = false;
    }

    // Create a new empty drawing
    public void newDrawing() {
        drawing = new DrawingContainer();
        isSaved = true;
    }

    // Check if the drawing is saved
    public boolean isSaved() {
        return isSaved;
    }

    // Update the saved status
    public void setSaved(boolean saved) {
        isSaved = saved;
    }

    // Save the drawing to a file
    public void saveDrawing(String fileName) throws IOException {

        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(fileName))) {

            output.writeObject(drawing);
        }

        isSaved = true;
    }

    // Load a drawing from a file
    public void loadDrawing(String fileName)
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(fileName))) {

            drawing = (DrawingContainer) input.readObject();
        }

        drawing.setDrawingAPI(drawingUtil);
        isSaved = true;
    }
}
