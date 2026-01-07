import java.io.File;
import java.util.Scanner;

public class PackageOperations {

    // ---------------- CREATE NODE PROJECT ----------------
    public static void createPackage(Scanner sc) {

        System.out.println("Enter base path (Example: C:\\Users\\Admin\\Desktop):");
        String basePath = sc.nextLine().trim();

        while (true) {
            System.out.print("Enter folder name (type 'stop' to finish): ");
            String folder = sc.nextLine().trim();

            if (folder.equalsIgnoreCase("stop")) break;

            basePath = basePath + File.separator + folder;
            File dir = new File(basePath);

            if (!dir.exists()) {
                dir.mkdirs();
                System.out.println("Created: " + dir.getAbsolutePath());
            }
        }

        File projectDir = new File(basePath);

        if (!projectDir.exists()) {
            System.out.println("Project folder not found!");
            return;
        }

        // -------- npm init -y --------
        File pkgJson = new File(projectDir, "package.json");
        if (!pkgJson.exists()) {
            System.out.println("\nRunning npm init -y...");
            runCommand("npm init -y", projectDir);
        } else {
            System.out.println("npm already initialized.");
        }

        // -------- Package list --------
        String[] packages = {
            "react", "react-dom", "express", "mongoose", "cors",
            "dotenv", "axios", "nodemon", "jsonwebtoken",
            "bcryptjs", "multer", "socket.io"
        };

        System.out.println("\n----- Available Node Packages -----");
        for (int i = 0; i < packages.length; i++) {
            System.out.println((i + 1) + ". " + packages[i]);
        }

        System.out.println("\nEnter package number or name");
        System.out.println("Type 'stop' to finish");

        while (true) {
            System.out.print("Package: ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("stop")) break;

            String pkgName = input;

            try {
                int index = Integer.parseInt(input);
                if (index >= 1 && index <= packages.length) {
                    pkgName = packages[index - 1];
                } else {
                    System.out.println("Invalid number!");
                    continue;
                }
            } catch (NumberFormatException ignored) {}

            System.out.println("Installing " + pkgName + "...");
            runCommand("npm install " + pkgName, projectDir);
        }

        System.out.println("\n✅ Node project ready at:");
        System.out.println(projectDir.getAbsolutePath());
    }

    // ---------------- DELETE FOLDER ----------------
    public static void deletePackage(Scanner sc) {

        System.out.print("Enter full folder path to delete: ");
        String path = sc.nextLine().trim();

        File folder = new File(path);

        if (!folder.exists()) {
            System.out.println("Folder not found!");
            return;
        }

        deleteRecursive(folder);
        System.out.println("Deleted: " + folder.getAbsolutePath());
    }

    private static void deleteRecursive(File file) {
        if (file.isDirectory()) {
            for (File f : file.listFiles()) {
                deleteRecursive(f);
            }
        }
        file.delete();
    }

    // ---------------- UPDATE PROJECT ----------------
    public static void updatePackage(Scanner sc) {

        System.out.print("Enter existing project path: ");
        String path = sc.nextLine().trim();

        File projectDir = new File(path);

        if (!projectDir.exists()) {
            System.out.println("Folder does not exist!");
            return;
        }

        File pkgJson = new File(projectDir, "package.json");
        if (!pkgJson.exists()) {
            System.out.println("npm not initialized. Running npm init -y...");
            runCommand("npm init -y", projectDir);
        }

        String[] packages = {
            "react", "react-dom", "express", "mongoose",
            "cors", "dotenv", "axios", "nodemon"
        };

        System.out.println("\nAvailable Packages:");
        for (int i = 0; i < packages.length; i++) {
            System.out.println((i + 1) + ". " + packages[i]);
        }

        System.out.println("\nType package number or name");
        System.out.println("Type 'stop' to finish");

        while (true) {
            System.out.print("Package: ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("stop")) break;

            String pkgName = input;

            try {
                int index = Integer.parseInt(input);
                if (index >= 1 && index <= packages.length) {
                    pkgName = packages[index - 1];
                } else {
                    System.out.println("Invalid number!");
                    continue;
                }
            } catch (Exception ignored) {}

            System.out.println("Installing " + pkgName + "...");
            runCommand("npm install " + pkgName, projectDir);
        }

        System.out.println("Update complete.");
    }

    // ---------------- RUN COMMAND ----------------
    private static void runCommand(String command, File directory) {
        try {
            ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", command);
            pb.directory(directory);
            pb.inheritIO();
            Process p = pb.start();
            p.waitFor();
        } catch (Exception e) {
            System.out.println("Command error: " + e.getMessage());
        }
    }
}
