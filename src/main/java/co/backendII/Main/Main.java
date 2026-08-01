package co.backendII.Main;

import co.backendII.application.service.CourseService;
import co.backendII.application.service.StudentService;
import co.backendII.domain.repository.CourseRepository;
import co.backendII.domain.repository.StudentRepository;
import co.backendII.infrastructure.repository.InMemoryCourseRepository;
import co.backendII.infrastructure.repository.InMemoryStudentRepository;
import co.backendII.presentation.console.MainMenu;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StudentRepository studentRepository = new InMemoryStudentRepository();
        CourseRepository courseRepository = new InMemoryCourseRepository();

        StudentService studentService = new StudentService(studentRepository);
        CourseService courseService = new CourseService(courseRepository);

        // Enrollment module (service, in-memory repository and console menu)
        // is still pending, following the "Complemento para finalizar
        // despues de clase" part of the assignment.

        MainMenu mainMenu = new MainMenu(studentService, courseService, scanner);
        mainMenu.run();

        scanner.close();
    }
}
