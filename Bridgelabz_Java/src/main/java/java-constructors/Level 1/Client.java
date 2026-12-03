/*
 * Program     : Client Management using Default and Parameterized Constructors
 * Description : Models a CRM Client record with client ID, name, email, and phone number,
 *               demonstrating both default constructor initialization and parameterized
 *               constructor instantiation using interactive Scanner input.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */

import java.util.Scanner;

public class Client {
    private String clientId;
    private String clientName;
    private String emailAddress;
    private String phoneNumber;

    // Default constructor providing sensible placeholder CRM values
    public Client() {
        this.clientId = "CL-000";
        this.clientName = "Unassigned Client";
        this.emailAddress = "pending@example.com";
        this.phoneNumber = "Not Provided";
    }

    // Parameterized constructor initializing all client attributes from caller inputs
    public Client(String clientId, String clientName, String emailAddress, String phoneNumber) {
        this.clientId = clientId;
        this.clientName = clientName;
        this.emailAddress = emailAddress;
        this.phoneNumber = phoneNumber;
    }

    // Displays formatted CRM profile details for this client instance
    public void displayClientProfile(String label) {
        System.out.println("\n========= " + label + " =========");
        System.out.println("Client ID : " + clientId);
        System.out.println("Name      : " + clientName);
        System.out.println("Email     : " + emailAddress);
        System.out.println("Phone     : " + phoneNumber);
        System.out.println("======================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Demonstrate default constructor values first
        Client placeholderClient = new Client();
        placeholderClient.displayClientProfile("DEFAULT CLIENT RECORD");

        System.out.println("\n=== Register New CRM Client ===");
        // Read actual client details from console
        System.out.print("Enter Client ID (e.g., CL-205): ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Client Full Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Email Address: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine().trim();

        // Demonstrate parameterized constructor using user-supplied data
        Client registeredClient = new Client(id, name, email, phone);
        registeredClient.displayClientProfile("REGISTERED CLIENT RECORD");

        scanner.close();
    }
}
