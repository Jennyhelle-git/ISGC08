package view;

import java.util.Scanner;
import consoleview.ConsoleView;

public class ViewFactory {

	public static ApplicationView createView(int choice, Scanner scanner) {

        if (choice == 1) {
        	return (ApplicationView) new View();
        } else {
        	return new ConsoleView(scanner);
        }
    }
}