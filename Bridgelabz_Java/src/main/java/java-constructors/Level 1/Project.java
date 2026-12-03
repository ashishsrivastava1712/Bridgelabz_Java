/*
 * Program     : Project Management Using Constructors
 * Description : Models a project record with ID, title, client name, and budget
 *               using both default and parameterized constructors, taking user
 *               input via Scanner and displaying formatted project summaries.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */

import java.util.Scanner;

public class Project {

    // Instance fields describing a single project entry
    private String projectCode;
    private String title;
    private String clientOrg;
    private double allocatedBudget;

    // Default constructor initializes a placeholder draft project
    public Project() {
        this.projectCode = "PRJ-000";
        this.title = "Unassigned Project";
        this.clientOrg = "Internal";
        this.allocatedBudget = 0.0;
    }

    // Parameterized constructor sets all project attributes from caller input
    public Project(String projectCode, String title, String clientOrg, double allocatedBudget) {
        this.projectCode = projectCode;
        this.title = title;
        this.clientOrg = clientOrg;
        this.allocatedBudget = Math.max(0.0, allocatedBudget);
    }

    // Determines a simple project scale tier based on allocated budget
    public String getBudgetTier() {
        if (allocatedBudget >= 1_000_000) {
            return "Enterprise";
        } else if (allocatedBudget >= 250_000) {
            return "Mid-Scale";
        } else {
            return "Starter";
        }
    }

    // Displays formatted project specifications on the console
    public void printSummary(String heading) {
        System.out.println("\n--- " + heading + " ---");
        System.out.println("Project Code : " + projectCode);
        System.out.println("Project Name : " + title);
        System.out.println("Client       : " + clientOrg);
        System.out.printf("Budget       : Rs. %.2f (%s)%n", allocatedBudget, getBudgetTier());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Demonstrate the default constructor before gathering user input
        Project draftProject = new Project();
        draftProject.printSummary("Default Draft Project");

        // Prompt the user for custom project details
        System.out.println("\nEnter details for a new project:");
        System.out.print("Project Code (e.g., PRJ-402): ");
        String code = scanner.nextLine().trim();

        System.out.print("Project Title: ");
        String name = scanner.nextLine().trim();

        System.out.print("Client Organization: ");
        String client = scanner.nextLine().trim();

        System.out.print("Allocated Budget (Rs.): ");
        double budget = scanner.nextDouble();

        // Construct the custom project via the parameterized constructor
        Project activeProject = new Project(code, name, client, budget);
        activeProject.printSummary("Registered Project Details");

        // Close scanner resource cleanly
        scanner.close();
    }
}
