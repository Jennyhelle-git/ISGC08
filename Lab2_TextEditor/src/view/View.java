package view;

import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import controller.Controller;

public class View extends JFrame {

    private JTextArea textArea;
    private Controller controller;
    private boolean updatingText = false;

    public View() {

        setTitle("Text Editor");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // Create menu bar
        JMenuBar menuBar = new JMenuBar();

        // Create File menu
        JMenu fileMenu = new JMenu("File");

        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem saveAsItem = new JMenuItem("Save As");
        JMenuItem exitItem = new JMenuItem("Exit");

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.add(exitItem);

        // Create Edit menu
        JMenu editMenu = new JMenu("Edit");

        JMenuItem cutItem = new JMenuItem("Cut");
        JMenuItem copyItem = new JMenuItem("Copy");
        JMenuItem pasteItem = new JMenuItem("Paste");

        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);

        setJMenuBar(menuBar);

        // Create text area
        textArea = new JTextArea();
        add(new JScrollPane(textArea));

     // Update controller when document changes
        textArea.getDocument().addDocumentListener(new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                updateModel();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateModel();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateModel();
            }

            private void updateModel() {
                if (controller != null && !updatingText) {
                    controller.editText(textArea.getText());
                }
            }
        });

        // Connect menu items to controller
        newItem.addActionListener(e -> controller.createNewDocument());

        openItem.addActionListener(e -> controller.showOpenDialog());

        saveItem.addActionListener(e -> controller.saveDocument());

        saveAsItem.addActionListener(e -> controller.saveAs());

        exitItem.addActionListener(e -> controller.exit());

        cutItem.addActionListener(e -> controller.cut());

        copyItem.addActionListener(e -> controller.copy());

        pasteItem.addActionListener(e -> controller.paste());
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                controller.exit();
            }
        });
    }

 // Display text in document
    public void displayText(String text) {
        updatingText = true;
        textArea.setText(text);
        updatingText = false;
    }

    // Show error message
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    // Connect view to controller
    public void setController(Controller controller) {
        this.controller = controller;
    }

    // Show dialog to choose a file to open
    public void showOpenDialog() {
        JFileChooser fileChooser = new JFileChooser();

        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            String fileName = fileChooser.getSelectedFile().getAbsolutePath();
            controller.openFile(fileName);
        }
    }

    // Show dialog to choose where to save the file
    public void showSaveDialog() {
        JFileChooser fileChooser = new JFileChooser();

        int result = fileChooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            String fileName = fileChooser.getSelectedFile().getAbsolutePath();
            controller.saveAs(fileName);
        }
    }

    // Cut selected text
    public void cutText() {
        textArea.cut();
    }

    // Copy selected text
    public void copyText() {
        textArea.copy();
    }

    // Paste text
    public void pasteText() {
        textArea.paste();
    }
    
 // Ask if the user wants to save changes
    public int confirmSaveChanges() {
        return JOptionPane.showConfirmDialog(
            this,
            "Do you want to save your changes?",
            "Unsaved changes",
            JOptionPane.YES_NO_CANCEL_OPTION
        );
    }
}