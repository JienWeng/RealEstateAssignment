import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class PropertyRegistration {

    private static final String USER_FILE = "users.txt";
    private static Map<String, String[]> users = new HashMap<>(); // Store user data

    public static void main(String[] args) {
        loadUsersFromFile();
        Scanner scanner = new Scanner(System.in);

        boolean validAgentName = false;
        String agentName = "";

        while (!validAgentName) {
            System.out.println("Welcome, Agent! Please enter your name: ");
            agentName = scanner.nextLine();

            String[] agentData = users.get(agentName);
            if (agentData != null && agentData.length >= 5 && agentData[5].equalsIgnoreCase("agent")) {
                validAgentName = true;
            } else {
                System.out.println("Agent not found or not authorized. Please try again.");
            }
        }

        String agentIdentityCard = users.get(agentName)[1];
        String agentPhone = users.get(agentName)[2];
        String agentEmail = users.get(agentName)[3];

        System.out.println("Hello, " + agentName + "!");
        System.out.println("Identity Card: " + agentIdentityCard);
        System.out.println("Phone: " + agentPhone);
        System.out.println("Email: " + agentEmail);

        int choice;
        do {
            System.out.println("\nChoose an option:");
            System.out.println("1. Assist Client in Property Registration");
            System.out.println("2. Modify Booking");
            System.out.println("3. Suggest Alternatives");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    assistClient(agentName);
                    break;
                case 2:
                    modifyBooking(agentName);
                    break;
                case 3:
                    suggestAlternatives(agentName);
                    break;
                case 4:
                    cancelBooking(agentName);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }

    private static void loadUsersFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userData = line.trim().split(",");
                users.put(userData[0], userData);
            }
        } catch (IOException e) {
            System.out.println("Error loading user data from file: " + e.getMessage());
        }
    }

    private static void displayAgentInfo(String agentName) {
        String[] agentData = users.get(agentName);
        System.out.println("Hello, " + agentName + "!");
        System.out.println("Identity Card: " + agentData[1]);
        System.out.println("Phone: " + agentData[2]);
        System.out.println("Email: " + agentData[3]);
    }

    private static void assistClient(String agentName) {
        System.out.println("Assisting client in property registration...");
        // Your logic for assisting the client
    }

    private static void modifyBooking(String agentName) {
        System.out.println("Modifying booking...");
        // Your logic for modifying the booking
    }

    private static void suggestAlternatives(String agentName) {
        System.out.println("Suggesting alternatives...");
        // Your logic for suggesting alternatives
    }

    private static void cancelBooking(String agentName) {
        System.out.println("Cancelling booking...");
        // Your logic for cancelling the booking
    }
}
