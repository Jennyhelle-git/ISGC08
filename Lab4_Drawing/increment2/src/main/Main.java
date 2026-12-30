
package main;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;

import controller.Controller;
import view.View;

public class Main {

    // Start the drawing application
    public static void main(String[] args) {

        Controller controller = new Controller();
        View view = new View();

        controller.setView(view);
        view.setController(controller);

        // Load the saved drawing if the file exists
        File file = new File("drawing.dat");

        if (file.exists()) {
            controller.loadDrawing("drawing.dat");
        }

        view.displayDrawing();
        view.setVisible(true);

        // Save the drawing when the application closes
        view.addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                controller.saveDrawing("drawing.dat");
            }
        });
    }
}
