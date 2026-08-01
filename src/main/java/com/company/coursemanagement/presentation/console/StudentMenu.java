package com.company.coursemanagement.presentation.console;

import com.company.coursemanagement.application.dto.student.StudentRequestDTO;
import com.company.coursemanagement.application.dto.student.StudentResponseDTO;
import com.company.coursemanagement.application.service.StudentService;
import com.company.coursemanagement.shared.exception.BusinessException;

import java.util.Scanner;

public class StudentMenu {

    private final StudentService studentService;
    private final ConsoleUtils console;
    private final Scanner scanner;

    public StudentMenu(StudentService studentService, Scanner scanner) {
        this.studentService = studentService;
        this.scanner = scanner;
        this.console = new ConsoleUtils(scanner);
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Create");
            System.out.println("2. Find By Id");
            System.out.println("3. List All");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("0. Back");

            int option = console.readInt("Select an option");

            switch (option) {
                case 1 -> create();
                case 2 -> findById();
                case 3 -> listAll();
                case 4 -> update();
                case 5 -> delete();
                case 0 -> back = true;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void create() {
        try {
            String firstName = console.readString("First name");
            String lastName = console.readString("Last name");
            String email = console.readString("Email");
            var birthDate = console.readDate("Birth date");

            StudentRequestDTO dto = new StudentRequestDTO(firstName, lastName, email, birthDate);
            StudentResponseDTO created = studentService.create(dto);
            System.out.println("Student created: " + created);
        } catch (BusinessException | IllegalArgumentException e) {
            console.printError(e.getMessage());
        }
    }

    private void findById() {
        try {
            Long id = console.readLong("Student id");
            StudentResponseDTO student = studentService.findById(id);
            System.out.println(student);
        } catch (BusinessException e) {
            console.printError(e.getMessage());
        }
    }

    private void listAll() {
        var students = studentService.findAll();
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        students.forEach(System.out::println);
    }

    private void update() {
        try {
            Long id = console.readLong("Student id to update");
            String firstName = console.readString("First name");
            String lastName = console.readString("Last name");
            String email = console.readString("Email");
            var birthDate = console.readDate("Birth date");

            StudentRequestDTO dto = new StudentRequestDTO(firstName, lastName, email, birthDate);
            StudentResponseDTO updated = studentService.update(id, dto);
            System.out.println("Student updated: " + updated);
        } catch (BusinessException | IllegalArgumentException e) {
            console.printError(e.getMessage());
        }
    }

    private void delete() {
        try {
            Long id = console.readLong("Student id to delete");
            studentService.delete(id);
            System.out.println("Student deleted.");
        } catch (BusinessException e) {
            console.printError(e.getMessage());
        }
    }
}
