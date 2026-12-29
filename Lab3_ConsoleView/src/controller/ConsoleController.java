package controller;

import java.io.IOException;
import model.Model;
import consoleview.ConsoleView;


public class ConsoleController {

    private Model model;
    private ConsoleView view;

    public ConsoleController(ConsoleView view) {
    	model = new Model();
    	this.view = view;
    	}

 // Start console application
    public void start() {
        int choice = view.showMenu();

        if (choice == 1) {
            readFile();
        } else if (choice == 2) {
            createFile();
        }
    }
    
 // Read a saved file
    private void readFile() {
        String fileName = view.readFile();

        try {
            String content = model.openFile(fileName);
            view.displayFile(fileName, content);
        } catch (IOException e) {
            view.showMessage("Could not open file.");
        }
    }
    
 // Create and save a new file
    private void createFile() {
        String fileName = view.getNewFileName();
        String content = view.getNewFileContent();

        model.setContent(content);

        try {
            model.saveFileAs(fileName);
            view.showMessage("File saved!");
        } catch (IOException e) {
            view.showMessage("Could not save file.");
        }
    }
}