import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n------ CONSOLE PROJECT MENU ------");
            System.out.println("1. Create Package");
            System.out.println("2. Delete Package");
            System.out.println("3. Update Package");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear

            switch (choice) {
                case 1:
                    PackageOperations.createPackage(sc);
                    break;
                case 2:
                    PackageOperations.deletePackage(sc);
                    break;
                case 3:
                    PackageOperations.updatePackage(sc);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
//javac Main.java PackageOperations.java
//java Maincd src


