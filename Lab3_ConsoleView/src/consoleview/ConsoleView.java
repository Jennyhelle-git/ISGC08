package consoleview;

import java.util.Scanner;
import view.ApplicationView;
import controller.ConsoleController;

public class ConsoleView implements ApplicationView {

    private Scanner scanner;

    public ConsoleView(Scanner scanner) {
    	this.scanner = scanner;
    	}
    
 // Start console view
    @Override
    public void start() {
        ConsoleController controller = new ConsoleController(this);
        controller.start();
    }
    
 // Show console menu
    public int showMenu() {
        System.out.println("1. Read file");
        System.out.println("2. Create new file");
        System.out.print("Your choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        return choice;
    }
    
 // Read and display a file
    public String readFile() {
        System.out.print("Enter file name including path: ");
        return scanner.nextLine();
    }
    
 // Display file content
    public void displayFile(String fileName, String content) {
        System.out.println(fileName + ": " + content);
    }
    
 // Ask for a new file name
    public String getNewFileName() {
        System.out.print("Enter file name including path: ");
        return scanner.nextLine();
    }
    
 // Ask for file content
    public String getNewFileContent() {
        System.out.print("Enter text: ");
        return scanner.nextLine();
    }
    
 // Display a message
    public void showMessage(String message) {
        System.out.println(message);
    }
}