package com.training.student;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.Scanner;

public class Main {
    // ANSI Color Codes
    public static final String RESET  = "\u001B[0m";
    public static final String RED    = "\u001B[31m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE   = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN   = "\u001B[36m";
    public static final String BOLD   = "\u001B[1m";

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class);
             Scanner scanner = new Scanner(System.in)) {

            StudentService studentService = context.getBean(StudentService.class);

            // Seed initial sample records
            studentService.addStudent("Aarav Patel", "aarav@example.com", "Java", 21);
            studentService.addStudent("Sneha Reddy", "sneha@example.com", "Spring", 22);

            while (true) {
                System.out.println("\n" + PURPLE + BOLD + "==================================================" + RESET);
                System.out.println(CYAN + BOLD + "   STUDENT MANAGEMENT SYSTEM (SPRING CORE)        " + RESET);
                System.out.println(PURPLE + BOLD + "==================================================" + RESET);
                System.out.println(BLUE + "  1." + RESET + " Add Student");
                System.out.println(BLUE + "  2." + RESET + " View All Students");
                System.out.println(BLUE + "  3." + RESET + " Search Students");
                System.out.println(BLUE + "  4." + RESET + " Update Student");
                System.out.println(BLUE + "  5." + RESET + " Delete Student");
                System.out.println(RED  + "  0." + RESET + " Exit");
                System.out.print(YELLOW + BOLD + "Enter choice: " + RESET);

                try {
                    int choice = Integer.parseInt(scanner.nextLine());

                    switch (choice) {
                        case 1:
                            System.out.print(CYAN + "Full Name: " + RESET);
                            String name = scanner.nextLine();
                            System.out.print(CYAN + "Email: " + RESET);
                            String email = scanner.nextLine();
                            System.out.print(CYAN + "Course: " + RESET);
                            String course = scanner.nextLine();
                            System.out.print(CYAN + "Age: " + RESET);
                            int age = Integer.parseInt(scanner.nextLine());
                            Student added = studentService.addStudent(name, email, course, age);
                            System.out.println(GREEN + BOLD + "✔ Added: " + RESET + added);
                            break;

                        case 2:
                            printStudentTable("ALL REGISTERED STUDENTS", studentService.getAllStudents());
                            break;

                        case 3:
                            System.out.print(CYAN + "Enter search keyword (name/email/course): " + RESET);
                            String keyword = scanner.nextLine();
                            printStudentTable("SEARCH RESULTS FOR '" + keyword + "'", studentService.searchStudents(keyword));
                            break;

                        case 4:
                            System.out.print(CYAN + "Enter Student ID to update: " + RESET);
                            int updateId = Integer.parseInt(scanner.nextLine());
                            System.out.print(CYAN + "New Full Name: " + RESET);
                            String newName = scanner.nextLine();
                            System.out.print(CYAN + "New Email: " + RESET);
                            String newEmail = scanner.nextLine();
                            System.out.print(CYAN + "New Course: " + RESET);
                            String newCourse = scanner.nextLine();
                            System.out.print(CYAN + "New Age: " + RESET);
                            int newAge = Integer.parseInt(scanner.nextLine());
                            studentService.updateStudent(updateId, newName, newEmail, newCourse, newAge);
                            System.out.println(GREEN + BOLD + "✔ Student updated successfully!" + RESET);
                            break;

                        case 5:
                            System.out.print(CYAN + "Enter Student ID to delete: " + RESET);
                            int deleteId = Integer.parseInt(scanner.nextLine());
                            boolean deleted = studentService.deleteStudent(deleteId);
                            if (deleted) {
                                System.out.println(GREEN + BOLD + "✔ Student deleted." + RESET);
                            } else {
                                System.out.println(RED + BOLD + "✘ Student ID not found." + RESET);
                            }
                            break;

                        case 0:
                            System.out.println(PURPLE + BOLD + "Exiting application... bye!" + RESET);
                            return;

                        default:
                            System.out.println(RED + "Invalid choice. Please enter 0-5." + RESET);
                    }
                } catch (NumberFormatException e) {
                    System.out.println(RED + BOLD + "✘ Error: Please enter a valid number." + RESET);
                } catch (Exception e) {
                    System.out.println(RED + BOLD + "✘ Error: " + e.getMessage() + RESET);
                }
            }
        }
    }

    private static void printStudentTable(String title, List<Student> students) {
        System.out.println("\n" + CYAN + BOLD + "--- " + title + " ---" + RESET);
        if (students.isEmpty()) {
            System.out.println(YELLOW + "No matching students found." + RESET);
            return;
        }
        System.out.printf(PURPLE + BOLD + "%-5s %-20s %-25s %-15s %-5s%n" + RESET,
                "ID", "FULL NAME", "EMAIL", "COURSE", "AGE");
        System.out.println(PURPLE + "-----------------------------------------------------------------------" + RESET);
        for (Student s : students) {
            System.out.printf("%-5d %-20s %-25s %-15s %-5d%n",
                    s.getId(), s.getFullName(), s.getEmail(), s.getCourse(), s.getAge());
        }
    }
}
