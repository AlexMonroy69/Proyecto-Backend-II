package co.backendII.presentation.console;

import co.backendII.application.service.CourseService;
import co.backendII.application.service.StudentService;

import java.util.Scanner;

public class MainMenu {

    private final StudentMenu studentMenu;
    private final CourseMenu courseMenu;
    private final ConsoleUtils console;

    public MainMenu(StudentService studentService,
                     CourseService courseService,
                     Scanner scanner) {
        this.studentMenu = new StudentMenu(studentService, scanner);
        this.courseMenu = new CourseMenu(courseService, scanner);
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
                case 3 -> System.out.println("Enrollment module is still in progress.");
                case 0 -> {
                    exit = true;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }
}
