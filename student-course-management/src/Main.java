import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String FILE_PATH = "../data/courses.txt";

    public static void main(String[] args) {
        CourseManager manager = new CourseManager();
        Scanner input = new Scanner(System.in);
        int choice = 0;

        System.out.println("=== Student Course Management ===");

        while (choice != 7) {
            System.out.println();
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course by Code");
            System.out.println("4. Compute Total Units");
            System.out.println("5. Save to File");
            System.out.println("6. Load from File");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number from 1 to 7.");
                choice = 0;
                continue;
            }

            if (choice == 1) {
                addCourse(manager, input);
            } else if (choice == 2) {
                manager.viewAllCourses();
            } else if (choice == 3) {
                searchCourse(manager, input);
            } else if (choice == 4) {
                int total = manager.getTotalUnits();
                System.out.println("Total credit units: " + total);
            } else if (choice == 5) {
                saveToFile(manager, input);
            } else if (choice == 6) {
                loadFromFile(manager, input);
            } else if (choice == 7) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice. Please enter a number from 1 to 7.");
            }
        }

        input.close();
    }

    private static void addCourse(CourseManager manager, Scanner input) {
        System.out.print("Enter course code: ");
        String code = input.nextLine();

        System.out.print("Enter course title: ");
        String title = input.nextLine();

        System.out.print("Enter credit units: ");
        try {
            int units = Integer.parseInt(input.nextLine().trim());
            manager.addCourse(code, title, units);
            System.out.println("Course added successfully.");

            // save changes to file after adding
            try {
                manager.saveToFile(FILE_PATH);
                System.out.println("File updated.");
            } catch (IOException e) {
                System.out.println("Could not update file.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Credit units must be a number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchCourse(CourseManager manager, Scanner input) {
        System.out.print("Enter course code to search: ");
        String code = input.nextLine();

        try {
            Course course = manager.searchByCode(code);
            if (course == null) {
                System.out.println("Course not found.");
            } else {
                System.out.println("Found: " + course.getCode() + " | " + course.getTitle() + " | " + course.getUnits() + " units");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void saveToFile(CourseManager manager, Scanner input) {
        System.out.print("Enter file path (press Enter for default " + FILE_PATH + "): ");
        String path = input.nextLine().trim();
        if (path.equals("")) {
            path = FILE_PATH;
        }

        try {
            manager.saveToFile(path);
            System.out.println("Courses saved to " + path);
        } catch (IOException e) {
            System.out.println("Could not save file.");
        }
    }

    private static void loadFromFile(CourseManager manager, Scanner input) {
        System.out.print("Enter file path (press Enter for default " + FILE_PATH + "): ");
        String path = input.nextLine().trim();
        if (path.equals("")) {
            path = FILE_PATH;
        }

        try {
            manager.loadFromFile(path);
            System.out.println("Courses loaded from " + path);
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println("Could not load file.");
        }
    }
}
