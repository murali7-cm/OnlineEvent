package event;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EventManagementSystem system = new EventManagementSystem();
        
        System.out.println("~~~~ ONLINE EVENT MANAGEMENT SYSTEM WELCOMES ~~~~");
        
        while (true) {
            System.out.println("\n ----- MAIN MENU -----");
            System.out.println("1. Admin Panel");
            System.out.println("2. Participant Panel");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }
            
            switch (choice) {
                case 1:
                    System.out.println("\nAccessing Admin Panel...");
                    system.showAdminPanel();
                    break;
                case 2:
                    System.out.println("\nAccessing Participant Panel...");
                    system.showParticipantPanel();
                    break;
                case 3:
                    System.out.println("Thank you for using the Event Management System!");
                    system.closeScanner();
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}

