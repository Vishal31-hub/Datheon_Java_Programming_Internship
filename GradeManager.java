import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Student Grade Management System - console application.
 * Stores students in an ArrayList and provides a menu for common operations.
 */
public class GradeManager {
    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> recordMarks();
                case 3 -> showClassStatistics();
                case 4 -> printReportCards();
                case 5 -> listStudents();
                case 0 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // ---------- Menu ----------
    private static void printMenu() {
        System.out.println("\n=== STUDENT GRADE MANAGEMENT SYSTEM ===");
        System.out.println("1. Add Student");
        System.out.println("2. Record Marks");
        System.out.println("3. Class Average & Median");
        System.out.println("4. Generate Report Cards");
        System.out.println("5. List Students");
        System.out.println("0. Exit");
    }

    // ---------- Operations ----------
    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        try {
            Student s = new Student(nextId++, name);
            students.add(s);
            System.out.println("Added: " + s.getName() + " (ID " + s.getId() + ")");
        } catch (IllegalArgumentException e) {
            nextId--; // roll back the id since the student wasn't created
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void recordMarks() {
        if (students.isEmpty()) {
            System.out.println("No students yet. Add a student first.");
            return;
        }
        int id = readInt("Enter student ID: ");
        Student s = findById(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Enter course name: ");
        String course = scanner.nextLine();
        double score = readDouble("Enter score (0-100): ");
        try {
            s.addGrade(course, score);
            System.out.println("Recorded " + score + " in " + course.trim() + " for " + s.getName());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void showClassStatistics() {
        List<Double> averages = new ArrayList<>();
        for (Student s : students) {
            if (s.hasGrades()) {
                averages.add(s.getAverage());
            }
        }
        if (averages.isEmpty()) {
            System.out.println("No grades recorded yet.");
            return;
        }

        double sum = 0;
        for (double a : averages) sum += a;
        double classAverage = sum / averages.size();

        Collections.sort(averages);
        int n = averages.size();
        double median = (n % 2 == 1)
                ? averages.get(n / 2)
                : (averages.get(n / 2 - 1) + averages.get(n / 2)) / 2.0;

        System.out.println("\n--- Class Statistics ---");
        System.out.println(String.format("Students with grades : %d", n));
        System.out.println(String.format("Class Average        : %.2f", classAverage));
        System.out.println(String.format("Class Median         : %.2f", median));
        System.out.println(String.format("Highest Average      : %.2f", averages.get(n - 1)));
        System.out.println(String.format("Lowest Average       : %.2f", averages.get(0)));
    }

    private static void printReportCards() {
        if (students.isEmpty()) {
            System.out.println("No students to report on.");
            return;
        }
        for (Student s : students) {
            System.out.println("\n==============================================");
            System.out.println(String.format("REPORT CARD - %s (ID: %d)", s.getName(), s.getId()));
            System.out.println("==============================================");
            if (!s.hasGrades()) {
                System.out.println("No grades recorded.");
                continue;
            }
            System.out.println(String.format("%-25s %10s", "Course", "Score"));
            System.out.println("----------------------------------------------");
            for (Map.Entry<String, Double> entry : s.getGrades().entrySet()) {
                System.out.println(String.format("%-25s %10.2f", entry.getKey(), entry.getValue()));
            }
            System.out.println("----------------------------------------------");
            System.out.println(String.format("%-25s %10.2f", "Average", s.getAverage()));
            System.out.println(String.format("%-25s %10.1f", "GPA (4.0 scale)", s.getGpa()));
            System.out.println(String.format("%-25s %10s", "Grade", s.getLetterGrade()));
        }
    }

    private static void listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        System.out.println(String.format("\n%-6s %-25s", "ID", "Name"));
        System.out.println("-------------------------------");
        for (Student s : students) {
            System.out.println(String.format("%-6d %-25s", s.getId(), s.getName()));
        }
    }

    // ---------- Helpers ----------
    private static Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
