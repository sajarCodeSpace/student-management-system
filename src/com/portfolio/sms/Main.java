package com.portfolio.sms;

import com.portfolio.sms.exception.InvalidMarksException;
import com.portfolio.sms.exception.StudentNotFoundException;
import com.portfolio.sms.model.Student;
import com.portfolio.sms.service.StudentService;
import com.portfolio.sms.util.FileHandler;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Entry point: a console-driven menu that exercises the whole system.
 * Data is auto-loaded on startup and auto-saved on exit (and after each
 * write operation) via {@link FileHandler}, demonstrating file handling.
 */
public class Main {

    private static final String DATA_FILE = "data/students.csv";

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService service = new StudentService();
    private static final FileHandler fileHandler = new FileHandler(DATA_FILE);

    public static void main(String[] args) {
        loadData();
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": addStudent(); break;
                case "2": viewAllStudents(); break;
                case "3": updateStudent(); break;
                case "4": deleteStudent(); break;
                case "5": searchByName(); break;
                case "6": addMark(); break;
                case "7": viewSortedByAverage(); break;
                case "8": viewClassSummary(); break;
                case "9": saveData(); break;
                case "0":
                    saveData();
                    running = false;
                    System.out.println("Data saved. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Search Student by Name");
        System.out.println("6. Add Mark to Student");
        System.out.println("7. View Students Sorted by Average");
        System.out.println("8. View Class Summary");
        System.out.println("9. Save Data to File");
        System.out.println("0. Save & Exit");
        System.out.print("Enter choice: ");
    }

    private static void addStudent() {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            if (service.exists(id)) {
                System.out.println("A student with ID " + id + " already exists.");
                return;
            }
            System.out.print("Enter Name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter Age: ");
            int age = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter Department: ");
            String department = scanner.nextLine().trim();

            service.addStudent(id, name, age, department);
            System.out.println("Student added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered. Please try again.");
        }
    }

    private static void viewAllStudents() {
        List<Student> all = service.getAllStudents();
        if (all.isEmpty()) {
            System.out.println("No students recorded yet.");
            return;
        }
        for (Student s : all) {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        try {
            System.out.print("Enter ID to update: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter new Name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter new Age: ");
            int age = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter new Department: ");
            String department = scanner.nextLine().trim();

            service.updateStudent(id, name, age, department);
            System.out.println("Student updated successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered. Please try again.");
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteStudent() {
        try {
            System.out.print("Enter ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            service.deleteStudent(id);
            System.out.println("Student deleted successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered. Please try again.");
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchByName() {
        System.out.print("Enter name keyword: ");
        String keyword = scanner.nextLine().trim();
        List<Student> results = service.searchByName(keyword);
        if (results.isEmpty()) {
            System.out.println("No matching students found.");
            return;
        }
        for (Student s : results) {
            System.out.println(s);
        }
    }

    private static void addMark() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter mark (0-100): ");
            int mark = Integer.parseInt(scanner.nextLine().trim());

            service.addMark(id, mark);
            System.out.println("Mark added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered. Please try again.");
        } catch (StudentNotFoundException | InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewSortedByAverage() {
        System.out.print("Descending order? (y/n): ");
        boolean descending = scanner.nextLine().trim().equalsIgnoreCase("y");
        List<Student> sorted = service.getSortedByAverage(descending);
        if (sorted.isEmpty()) {
            System.out.println("No students recorded yet.");
            return;
        }
        for (Student s : sorted) {
            System.out.println(s);
        }
    }

    private static void viewClassSummary() {
        System.out.println("Total students: " + service.getTotalStudents());
        System.out.printf("Class average: %.2f%n", service.getClassAverage());
    }

    private static void loadData() {
        try {
            List<Student> loaded = fileHandler.loadFromFile();
            service.loadAll(loaded);
            System.out.println("Loaded " + loaded.size() + " student record(s) from " + DATA_FILE);
        } catch (IOException e) {
            System.out.println("Could not load existing data: " + e.getMessage());
        }
    }

    private static void saveData() {
        try {
            fileHandler.saveToFile(service.getAllStudents());
            System.out.println("Data saved to " + DATA_FILE);
        } catch (IOException e) {
            System.out.println("Could not save data: " + e.getMessage());
        }
    }
}
