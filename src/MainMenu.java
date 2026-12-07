import java.util.Scanner;

public class MainMenu 
{
    public static void main(String[] args) 
    {
    	User user = new User(null, null, null, null, null, null);
        Scanner input = new Scanner(System.in);
        boolean exit = false;

        while (!exit) 
        {
            displayMainMenu();
            try {
                int choice = input.nextInt();
                input.nextLine(); 

                switch (choice) 
                {
                    case 1:
                        //login;
                        break;
                    case 2:
                    	user.registration(input);
                        break;
                    case 3:
                        exit = true;
                        System.out.println("Exiting the program.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select again.");
                        break;
                }
            } catch (Exception e) 
            {
                System.out.println("An error occurred: " + e.getMessage());
                input.nextLine(); 
            }
        }
    }
    private static void displayMainMenu() 
    {
        System.out.println("=====================================");
        System.out.println("       Real Estate Management System");
        System.out.println("=====================================");
        System.out.println("1. Login");
        System.out.println("2. Register Users"); 
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }
}