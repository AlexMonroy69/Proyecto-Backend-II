package com.company.coursemanagement.presentation.console;

import com.company.coursemanagement.application.service.CourseService;
import com.company.coursemanagement.application.service.EnrollmentService;
import com.company.coursemanagement.application.service.StudentService;

import java.util.Scanner;

public class MainMenu {

    private final StudentMenu studentMenu;
    private final CourseMenu courseMenu;
    private final EnrollmentMenu enrollmentMenu;
    private final ConsoleUtils console;

    public MainMenu(StudentService studentService,
                     CourseService courseService,
                     EnrollmentService enrollmentService,
                     Scanner scanner) {
        this.studentMenu = new StudentMenu(studentService, scanner);
        this.courseMenu = new CourseMenu(courseService, scanner);
        this.enrollmentMenu = new EnrollmentMenu(enrollmentService, scanner);
        this.console = new ConsoleUtils(scanner);
    }

    public void run() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n===== Course Management System =====");
            System.out.println("1. Students");
            System.out.println("2. Courses");
            System.out.println("3. Enrollments");
            System.out.println("0. Exit");

            int option = console.readInt("Select an option");

            switch (option) {
                case 1 -> studentMenu.show();
                case 2 -> courseMenu.show();
                case 3 -> enrollmentMenu.show();
                case 0 -> {
                    exit = true;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }
}
