package controller;

import java.io.IOException;

import model.Model;
import view.View;

public class Controller {

    private Model model;
    private View view;

    public Controller() {
        model = new Model();
    }

    // Connect view to controller
    public void setView(View view) {
        this.view = view;
    }

 // Create a new document
    public void createNewDocument() {
        if (confirmSaveChanges()) {
            model.newDocument();
            view.displayText("");
        }
    }

    // Edit document text
    public void editText(String text) {
        model.setContent(text);
    }

    // Show dialog to open a file
    public void showOpenDialog() {
        view.showOpenDialog();
    }

 // Open a file
    public void openFile(String fileName) {
        if (confirmSaveChanges()) {
            try {
                String content = model.openFile(fileName);
                view.displayText(content);
            } catch (IOException e) {
                view.showError("Could not open file.");
            }
        }
    }

    // Save document
    public void saveDocument() {
        if (model.hasFilePath()) {
            try {
                model.saveFile();
            } catch (IOException e) {
                view.showError("Could not save file.");
            }
        } else {
            saveAs();
        }
    }

    // Show dialog to save a document
    public void saveAs() {
        view.showSaveDialog();
    }

    // Save document with selected file name
    public void saveAs(String fileName) {
        try {
            model.saveFileAs(fileName);
        } catch (IOException e) {
            view.showError("Could not save file.");
        }
    }

    // Cut selected text
    public void cut() {
        view.cutText();
    }

    // Copy selected text
    public void copy() {
        view.copyText();
    }

    // Paste text
    public void paste() {
        view.pasteText();
    }
    
 // Exit application
    public void exit() {
        if (model.hasUnsavedChanges()) {
            int answer = view.confirmSaveChanges();

            if (answer == 0) {
                saveDocument();

                if (!model.hasUnsavedChanges()) {
                    System.exit(0);
                }

            } else if (answer == 1) {
                System.exit(0);
            }

        } else {
            System.exit(0);
        }
    }
    
 // Check if unsaved changes should be saved
    private boolean confirmSaveChanges() {
        if (!model.hasUnsavedChanges()) {
            return true;
        }

        int answer = view.confirmSaveChanges();

        if (answer == 0) {
            saveDocument();
            return !model.hasUnsavedChanges();
        }

        if (answer == 1) {
            return true;
        }

        return false;
    }
}