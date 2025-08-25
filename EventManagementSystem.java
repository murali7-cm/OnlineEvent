package event;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class EventManagementSystem {
    private HashMap<String, Participant> participants;
    private HashMap<String, Event> events;
    private Scanner scanner;
    
    public EventManagementSystem() {
        participants = new HashMap<>();
        events = new HashMap<>();
        scanner = new Scanner(System.in);
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        events.put("1", new Event("1", "Hackathon"));
        events.put("2", new Event("2", "Project Expo"));
        events.put("3", new Event("3", "Short Film Making"));
        events.put("4", new Event("4", "Performathon"));
        
       
    }
    
    public void showAdminPanel() {
        while (true) {
            System.out.println("\n=== ADMIN PANEL ===");
            System.out.println("1. Add Participant");
            System.out.println("2. Delete Participant");
            System.out.println("3. View All Participants");
            System.out.println("4. View Event Registrations");
            System.out.println("5. Exit to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getValidIntegerInput();
            
            switch (choice) {
                case 1:
                    addParticipant();
                    break;
                case 2:
                    deleteParticipant();
                    break;
                case 3:
                    viewAllParticipants();
                    break;
                case 4:
                    viewEventRegistrations();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private void addParticipant() {
        System.out.println("\n--- Add New Participant ---");
        
        System.out.print("Enter Participant ID: ");
        String participantId = scanner.nextLine().trim();
        
        if (participants.containsKey(participantId)) {
            System.out.println("Participant ID already exists!");
            return;
        }
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine().trim();
        
        if (!isValidPhoneNumber(phone)) {
            System.out.println("Invalid phone number! Please enter exactly 10 digits. ");
            return;
        }
         
        
        System.out.print("Enter TeamName: ");
        String TeamName  = scanner.nextLine().trim();
        
        
        
        if (participantId.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            System.out.println("All fields are required!");
            return;
        }
        
        Participant newParticipant = new Participant(participantId, name, email, phone, TeamName);
        participants.put(participantId, newParticipant);
        System.out.println("Participant added successfully!");
    }
    
   
	

    private void deleteParticipant() {
        System.out.println("\n--- Delete Participant ---");
        
        System.out.print("Enter Participant ID to delete: ");
        String participantId = scanner.nextLine().trim();
        
        if (participants.containsKey(participantId)) {
            for (Event event : events.values()) {
                event.unregisterParticipant(participantId);
            }
            
            participants.remove(participantId);
            System.out.println("Participant deleted successfully!");
        } else {
            System.out.println("Participant not found!");
        }
    }
    
    private void viewAllParticipants() {
        System.out.println("\n--- All Participants ---");
        
        if (participants.isEmpty()) {
            System.out.println("No participants found.");
            return;
        }
        
        for (Participant participant : participants.values()) {
            System.out.println(participant);
        }
        
        System.out.println("Total Participants: " + participants.size());
    }
    
    private void viewEventRegistrations() {
        System.out.println("\n--- Event Registrations ---");
        
        if (events.isEmpty()) {
            System.out.println("No events found.");
            return;
        }
        
        for (Event event : events.values()) {
            System.out.println("\n" + event);
            
            HashMap<String, String> participantDetails = event.getParticipantDetails();
            if (participantDetails.isEmpty()) {
                System.out.println("  No participants registered.");
            } else {
                System.out.println("  Registered Participants:");
                for (String participantId : participantDetails.keySet()) {
                    String participantName = participantDetails.get(participantId);
                    System.out.println("    " + participantId + " - " + participantName);
                }
            }
        }
    }
    
    public void showParticipantPanel() {
        System.out.println("\n=== PARTICIPANT PANEL ===");
        
        System.out.print("Enter your Participant ID: ");
        String participantId = scanner.nextLine().trim();
        
        if (!participants.containsKey(participantId)) {
            System.out.println("Participant not found! Please contact admin.");
            return;
        }
        
        Participant participant = participants.get(participantId);
        System.out.println("Welcome, " + participant.getName() + "!");
        
        while (true) {
            System.out.println("\n1. View Available Events");
            System.out.println("2. Register for Event");
            System.out.println("3. View My Registrations");
            System.out.println("4. Unregister from Event");
            System.out.println("5. Exit to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getValidIntegerInput();
            
            switch (choice) {
                case 1:
                    viewAvailableEvents();
                    break;
                case 2:
                    registerForEvent(participant);
                    break;
                case 3:
                    viewMyRegistrations(participant);
                    break;
                case 4:
                    unregisterFromEvent(participant);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    // Method to view available events
    private void viewAvailableEvents() {
        System.out.println("\n--- Available Events ---");
        
        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }
        
        // Using for-each loop to iterate through HashMap
        for (Event event : events.values()) {
            System.out.println(event);
            if (event.isFull()) {
                System.out.println("  Status: FULL");
            } else {
                System.out.println("  Status: Available");
            }
        }
    }
    
    // Method to register for an event
    private void registerForEvent(Participant participant) {
        System.out.println("\n--- Register for Event ---");
        
        System.out.print("Enter Event ID: ");
        String eventId = scanner.nextLine().trim();
        
        if (!events.containsKey(eventId)) {
            System.out.println("Event not found!");
            return;
        }
        
        Event event = events.get(eventId);
        
        if (event.isFull()) {
            System.out.println("Sorry, this event is full!");
            return;
        }
        
        // Check if participant is already registered
        if (event.getRegisteredParticipantIds().contains(participant.getParticipantId())) {
            System.out.println("You are already registered for this event!");
            return;
        }
        
        // Register participant for the event
        boolean success = event.registerParticipant(participant.getParticipantId(), participant.getName());
        
        if (success) {
            // Also update participant's registered events list
            participant.registerForEvent(event.getEventName());
            System.out.println("Successfully registered for " + event.getEventName() + "!");
        } else {
            System.out.println("Registration failed!");
        }
    }
    
    // Method to view participant's registrations
    private void viewMyRegistrations(Participant participant) {
        System.out.println("\n--- My Registrations ---");
        
        ArrayList<String> registeredEvents = participant.getRegisteredEvents();
        
        if (registeredEvents.isEmpty()) {
            System.out.println("You are not registered for any events.");
            return;
        }
        
        System.out.println("You are registered for the following events:");
        // Using for loop to iterate through ArrayList
        for (int i = 0; i < registeredEvents.size(); i++) {
            System.out.println((i + 1) + ". " + registeredEvents.get(i));
        }
    }
    
    // Method to unregister from an event
    private void unregisterFromEvent(Participant participant) {
        System.out.println("\n--- Unregister from Event ---");
        
        ArrayList<String> registeredEvents = participant.getRegisteredEvents();
        
        if (registeredEvents.isEmpty()) {
            System.out.println("You are not registered for any events.");
            return;
        }
        
        System.out.println("Your registered events:");
        // Using for loop to iterate through ArrayList
        for (int i = 0; i < registeredEvents.size(); i++) {
            System.out.println((i + 1) + ". " + registeredEvents.get(i));
        }
        
        System.out.print("Enter event name to unregister: ");
        String eventName = scanner.nextLine().trim();
        
        // Find the event by name
        Event targetEvent = null;
        for (Event event : events.values()) {
            if (event.getEventName().equalsIgnoreCase(eventName)) {
                targetEvent = event;
                break;
            }
        }
        
        if (targetEvent != null) {
            // Unregister from event
            targetEvent.unregisterParticipant(participant.getParticipantId());
            // Remove from participant's list
            participant.unregisterFromEvent(eventName);
            System.out.println("Successfully unregistered from " + eventName + "!");
        } else {
            System.out.println("Event not found!");
        }
    }
    
    // Utility method to get valid integer input
    private int getValidIntegerInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
    
    private boolean isValidPhoneNumber(String phone) {
        if (phone == null) {
            return false;
        }
        int digitCount = 0;
        for (int i = 0; i < phone.length(); i++) {
            char c = phone.charAt(i);
            if (c >= '0' && c <= '9') {
                digitCount++;
            } else if (c == ' ' || c == '-' || c == '(' || c == ')') {
                // allowed separators
            } else {
                return false; // contains invalid character
            }
        }
        return digitCount == 10;
    }
    
    
    // Method to close scanner
    public void closeScanner() {
        scanner.close();
    }
}
