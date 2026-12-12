
package communitypantry;

import java.util.Scanner;

public class Main {
	private static final Scanner scanner = new Scanner(System.in);
	private static final PantrySystem pantry = new PantrySystem();

	public static void main(String[] args) {
		boolean running = true;
		System.out.println("Welcome to Community Pantry Management System");
		while (running) {
			displayMenu();
			int choice = readInteger("Enter your choice: ");
			switch (choice) {
			
			case 1:
				registerItemMenu();
				break;
				
			case 2:
				lookupItemMenu();
				break;
				
			case 3:
				registerRequestMenu();
				break;
				
			case 4:
				pantry.processPendingRequestsFIFO();
				break;
				
			case 5:
				pantry.displayAllRequests();
				break;
				
			case 6:
				pantry.displayAllItems();
				break;
				
			case 7:
				lowStockMenu();
				break;
				
			case 8:
				 pantry.processPendingRequestsByPriority();
				 break;
				   
			case 9:
				pantry.saveData();
				break;
				
			case 10:
				pantry.loadData();
				break;
				
			case 11:
				   pantry.displayRequestSummary();
				   break;
				   
			case 0:
				running = false;
				System.out.println("Thank you for using the Community Pantry Management System.");
				break;
				
			default:
				System.out.println("Invalid menu option. Please choose from 0 to 11.");
			}
		}
		scanner.close();
	}

	private static void displayMenu() {
		   System.out.println("\n========== MAIN MENU ==========");
		   System.out.println("1. Register Item");
		   System.out.println("2. Find Item");
		   System.out.println("3. Register Request");
		   System.out.println("4. Process Pending Requests (FIFO)");
		   System.out.println("5. Display Request Status / History");
		   System.out.println("6. Display All Items");
		   System.out.println("7. Low-Stock Report");
		   System.out.println("8. Process Pending Requests (Priority)");
		   System.out.println("9. Save Data");
		   System.out.println("10. Load Data");
		   System.out.println("11. Display Request Summary");
		   System.out.println("0. Exit");
		   System.out.println("===============================");
		}

	private static void registerItemMenu() {
		System.out.println("\n--- ITEM REGISTRATION ---");
		System.out.print("Enter Item ID (e.g. R001): ");
		String id = scanner.nextLine();
		System.out.print("Enter Item Name: ");
		String name = scanner.nextLine();
		int stock = readInteger("Enter Opening Stock (0-1000): ");
		pantry.registerItem(id, name, stock);
	}

	private static void lookupItemMenu() {
		System.out.print("Enter Item ID: ");
		pantry.lookupItem(scanner.nextLine());
	}

	private static void registerRequestMenu() {
		   System.out.println("\n--- REQUEST REGISTRATION ---");
		   System.out.print("Enter Request ID (e.g. Q001): ");
		   String requestId = scanner.nextLine();
		   System.out.print("Enter Item ID: ");
		   String itemId = scanner.nextLine();
		   int quantity = readInteger("Enter Request Quantity (1-1000): ");
		   System.out.println("Select Priority:");
		   System.out.println("1. HIGH");
		   System.out.println("2. NORMAL");
		   System.out.println("3. LOW");
		   int priority = readInteger("Enter Priority (1-3): ");
		   pantry.registerRequest(requestId, itemId, quantity, priority);
		}

	private static void lowStockMenu() {
		int threshold = readNonNegativeInteger("Enter Stock Threshold (0 or above): ");
		pantry.displayLowStockItems(threshold);
	}

	// Keeps asking until the user enters a whole number.
	private static int readInteger(String prompt) {
		while (true) {
			System.out.print(prompt);
			String input = scanner.nextLine().trim();
			try {
				return Integer.parseInt(input);
			} catch (NumberFormatException e) {
				System.out.println("Invalid number. Please enter a whole number.");
			}
		}
	}

	private static int readNonNegativeInteger(String prompt) {
		while (true) {
			int value = readInteger(prompt);
			if (value >= 0)
				return value;
			System.out.println("The value cannot be negative. Please try again.");
		}

	}

}