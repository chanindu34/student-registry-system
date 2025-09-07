import java.util.List;
import java.util.Scanner;

public class StudentRegistryApp {
    private static StudentService studentService = new StudentService();
    private static Scanner inputScanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize the database
        DBConnector.initializeDatabase();

        System.out.println("=== Welcome to Student Registry System ===");

        while (true) {
            displayMainMenu();
            int userChoice = getIntegerInput("Please select an option: ");

            switch (userChoice) {
                case 1 -> registerNewStudent();
                case 2 -> displayAllStudents();
                case 3 -> searchStudentById();
                case 4 -> modifyStudentRecord();
                case 5 -> removeStudentRecord();
                case 6 -> searchStudentsByName();
                case 7 -> {
                    System.out.println("Thank you for using Student Registry System!");
                    System.out.println("Have a great day!");
                    return;
                }
                default -> System.out.println("Invalid selection! Please choose a valid option.");
            }
        }
    }

    private static void displayMainMenu() {
        System.out.println("\n=== Student Registry Menu ===");
        System.out.println("1. Register New Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Modify Student Record");
        System.out.println("5. Remove Student Record");
        System.out.println("6. Search Students by Name");
        System.out.println("7. Exit Application");
    }

    private static void registerNewStudent() {
        System.out.println("\n=== Register New Student ===");

        String fullName = getTextInput("Enter full name: ");
        String emailAddress = getTextInput("Enter email address: ");
        int studentAge = getIntegerInput("Enter age: ");
        String department = getTextInput("Enter department: ");

        if (validateStudentData(fullName, emailAddress, studentAge, department)) {
            StudentRecord newRecord = new StudentRecord(fullName, emailAddress, studentAge, department);
            if (studentService.createStudent(newRecord)) {
                System.out.println("Student registered successfully!");
            } else {
                System.out.println("Registration failed. Please try again.");
            }
        }
    }

    private static void displayAllStudents() {
        System.out.println("\n=== All Registered Students ===");
        List<StudentRecord> allStudents = studentService.retrieveAllStudents();

        if (allStudents.isEmpty()) {
            System.out.println("No students found in the registry.");
        } else {
            System.out.println("Total registered students: " + allStudents.size());
            System.out.println("=".repeat(90));
            for (StudentRecord record : allStudents) {
                System.out.println(record);
            }
        }
    }

    private static void searchStudentById() {
        System.out.println("\n=== Search Student by ID ===");
        int searchId = getIntegerInput("Enter student ID: ");

        StudentRecord foundRecord = studentService.findStudentById(searchId);
        if (foundRecord != null) {
            System.out.println("Student record found:");
            System.out.println(foundRecord);
        } else {
            System.out.println("No student found with ID: " + searchId);
        }
    }

    private static void modifyStudentRecord() {
        System.out.println("\n=== Modify Student Record ===");
        int studentId = getIntegerInput("Enter student ID to modify: ");

        StudentRecord currentRecord = studentService.findStudentById(studentId);
        if (currentRecord == null) {
            System.out.println("No student found with ID: " + studentId);
            return;
        }

        System.out.println("Current record:");
        System.out.println(currentRecord);
        System.out.println("Enter updated information (press Enter to keep current value):");

        String fullName = getTextInputWithDefault("Enter full name: ", currentRecord.getFullName());
        String emailAddress = getTextInputWithDefault("Enter email address: ", currentRecord.getEmailAddress());
        int studentAge = getIntegerInputWithDefault("Enter age: ", currentRecord.getStudentAge());
        String department = getTextInputWithDefault("Enter department: ", currentRecord.getDepartment());

        if (validateStudentData(fullName, emailAddress, studentAge, department)) {
            StudentRecord updatedRecord = new StudentRecord(studentId, fullName, emailAddress, studentAge, department);
            if (studentService.modifyStudent(updatedRecord)) {
                System.out.println("Student record updated successfully!");
            } else {
                System.out.println("Update failed. Please try again.");
            }
        }
    }

    private static void removeStudentRecord() {
        System.out.println("\n=== Remove Student Record ===");
        int studentId = getIntegerInput("Enter student ID to remove: ");

        StudentRecord recordToRemove = studentService.findStudentById(studentId);
        if (recordToRemove == null) {
            System.out.println("No student found with ID: " + studentId);
            return;
        }

        System.out.println("Record to be removed:");
        System.out.println(recordToRemove);
        String confirmation = getTextInput("Are you sure you want to remove this record? (yes/no): ");

        if (confirmation.equalsIgnoreCase("yes")) {
            if (studentService.removeStudent(studentId)) {
                System.out.println("Student record removed successfully!");
            } else {
                System.out.println("Removal failed. Please try again.");
            }
        } else {
            System.out.println("Removal operation cancelled.");
        }
    }

    private static void searchStudentsByName() {
        System.out.println("\n=== Search Students by Name ===");
        String searchTerm = getTextInput("Enter name to search: ");

        List<StudentRecord> matchingStudents = studentService.findStudentsByName(searchTerm);
        if (matchingStudents.isEmpty()) {
            System.out.println("No students found matching: " + searchTerm);
        } else {
            System.out.println("Found " + matchingStudents.size() + " matching student(s):");
            System.out.println("=".repeat(90));
            for (StudentRecord record : matchingStudents) {
                System.out.println(record);
            }
        }
    }

    // Input validation methods
    private static boolean validateStudentData(String fullName, String emailAddress, int studentAge, String department) {
        if (fullName.trim().isEmpty()) {
            System.out.println("Validation Error: Full name is required.");
            return false;
        }
        if (!isValidEmail(emailAddress)) {
            System.out.println("Validation Error: Please enter a valid email address.");
            return false;
        }
        if (studentAge < 16 || studentAge > 65) {
            System.out.println("Validation Error: Age must be between 16 and 65.");
            return false;
        }
        if (department.trim().isEmpty()) {
            System.out.println("Validation Error: Department is required.");
            return false;
        }
        return true;
    }

    private static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".") && email.length() > 5;
    }

    private static String getTextInput(String prompt) {
        System.out.print(prompt);
        return inputScanner.nextLine().trim();
    }

    private static String getTextInputWithDefault(String prompt, String defaultValue) {
        System.out.print(prompt + " [Current: " + defaultValue + "]: ");
        String userInput = inputScanner.nextLine().trim();
        return userInput.isEmpty() ? defaultValue : userInput;
    }

    private static int getIntegerInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(inputScanner.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static int getIntegerInputWithDefault(String prompt, int defaultValue) {
        System.out.print(prompt + " [Current: " + defaultValue + "]: ");
        String userInput = inputScanner.nextLine().trim();
        if (userInput.isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(userInput);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid input, keeping current value: " + defaultValue);
            return defaultValue;
        }
    }
}