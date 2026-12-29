package main;

import java.util.Scanner;

import controller.Controller;
import view.ApplicationView;
import view.View;
import view.ViewFactory;

public class Main {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Choose view:");
		System.out.println("1. Graphical");
		System.out.println("2. Console");
		System.out.print("Your choice: ");

		int choice = scanner.nextInt();
		
		ApplicationView applicationView =
				ViewFactory.createView(choice, scanner);
		
		if (choice == 1) {
			View view = (View) applicationView;
			
			Controller controller = new Controller();
			controller.setView(view);
			view.setController(controller);
			}
		
		applicationView.start();
		}
}