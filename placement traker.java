import java.util.ArrayList;
import java.util.Scanner;

class PlacementTracker {

    static class Company {
        String name;
        String role;
        String status;

        Company(String name, String role, String status) {
            this.name = name;
            this.role = role;
            this.status = status;
        }

        public String toString() {
            return "Company: " + name + 
                   " | Role: " + role + 
                   " | Status: " + status;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Company> companies = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Placement Tracker ---");
            System.out.println("1. Add Company");
            System.out.println("2. View Companies");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Company Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Role: ");
                    String role = sc.nextLine();

                    System.out.print("Enter Status (Applied/Interview/Selected/Rejected): ");
                    String status = sc.nextLine();

                    companies.add(new Company(name, role, status));
                    System.out.println("Company added successfully!");
                    break;

                case 2:
                    if (companies.isEmpty()) {
                        System.out.println("No companies added yet.");
                    } else {
                        for (Company c : companies) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}