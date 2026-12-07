import java.io.*;
import java.util.*;

public class PropertyProgram 
{
    private static final String FILE_NAME = "C:\\Users\\Mervin\\Documents\\c++\\RealEstateAssignment\\src\\agents.txt";
    private static List<Agent> agents = new ArrayList<>();

    public static void main(String[] args) {
        loadAgentsFromFile();

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Agent Program Menu:");
            System.out.println("----------------------------");
            System.out.println("1. Display Agents");
            System.out.println("2. Register Agent");
            System.out.println("3. Update Agent Property");
            System.out.println("4. Save and Exit");
            System.out.println("----------------------------");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    displayAgents();
                    break;
                case 2:
                    registerAgent(scanner);
                    break;
                case 3:
                    updateAgentProperty(scanner);
                    break;
                case 4:
                    saveAgentsToFile();
                    System.out.println("Agents saved. Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        scanner.close();
    }

    private static void loadAgentsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    String name = data[0];
                    int age = Integer.parseInt(data[1]);
                    String phoneNumber = data[2];
                    String property = data[3];
                    agents.add(new Agent(name, age, phoneNumber,property));
                } else {
                    System.out.println("Invalid data: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading agents from file: " + e.getMessage());
        }
    }

    private static void displayAgents() {
        if (agents.isEmpty()) {
            System.out.println("No agents to display.");
        } else {
            System.out.println("Agents:");
            System.out.println("----------------------------");
            for (Agent agent : agents) {
                System.out.println(agent);
                System.out.println("----------------------------");
            }
        }
    }

    private static void registerAgent(Scanner scanner) {
    	    String name="";
    	    boolean validName = false;
    	    while (!validName) {
    	        System.out.print("Enter agent name: ");
    	        name = scanner.nextLine();
    	        if (name.matches("^[a-zA-Z ]+$")) {
    	            validName = true;
    	        } else {
    	            System.out.println("Invalid name input. Please try again.");
    	        }
    	    }
    	    int age=0;
    	    boolean validAge = false;
    	    while (!validAge) {
    	        System.out.print("Enter agent age: ");
    	        String ageInput = scanner.nextLine();
    	        try {
    	            age = Integer.parseInt(ageInput);
    	            validAge = true;
    	        } catch (NumberFormatException e) {
    	            System.out.println("Invalid age input. Please try again.");
    	        }
    	    }
    	    
    	    String phoneNumber="";
    	    boolean validPhoneNumber = false;
    	    while (!validPhoneNumber) {
    	        System.out.print("Enter agent phone number (without'-'): ");
    	        phoneNumber = scanner.nextLine();
    	        if (phoneNumber.matches("\\d{1,10}")) {
    	            validPhoneNumber = true;
    	        } else {
    	            System.out.println("Invalid phone number input. Please enter up to 10 digits without symbols or letters.");
    	        }
    	    }
    	    
    	    // Set property to an empty string for now
    	    Agent agent = new Agent(name, age, phoneNumber,"");
    	    agents.add(agent);

    	    System.out.println("Agent registered successfully!");
    	    updateFile();
    	}

    private static void updateAgentProperty(Scanner scanner) {
    	System.out.print("Enter agent name: ");
        String name = scanner.nextLine();

        Agent agentToUpdate = null;
        for (Agent agent : agents) {
            if (agent.getName().equalsIgnoreCase(name)) {
                agentToUpdate = agent;
                break;
            }
        }

        if (agentToUpdate != null) {
            System.out.print("Enter new property: ");
            String property = scanner.nextLine();
            agentToUpdate.setProperty(property);
            System.out.println("Agent property updated successfully!");
            updateFile();
        } else {
            System.out.println("Agent not found.Please try again");
        }
    }
    
    private static void updateFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Agent agent : agents) {
                writer.write(agent.getName() + "," + agent.getAge() + "," + agent.getPhoneNumber() + "," + agent.getProperty());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error updating file: " + e.getMessage());
        }
    }
    private static void saveAgentsToFile() {
    	updateFile();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Agent agent : agents) {
                writer.write(agent.getName() + "," + agent.getAge() + "," + agent.getPhoneNumber() + "," + agent.getProperty());
                writer.newLine();
            }
            System.out.println("Agents saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving agents to file: " + e.getMessage());
        }
    }
}