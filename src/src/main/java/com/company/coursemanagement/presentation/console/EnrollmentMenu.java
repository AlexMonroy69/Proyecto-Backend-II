package com.company.coursemanagement.presentation.console;

import com.company.coursemanagement.application.dto.enrollment.EnrollmentRequestDTO;
import com.company.coursemanagement.application.dto.enrollment.EnrollmentResponseDTO;
import com.company.coursemanagement.application.service.EnrollmentService;
import com.company.coursemanagement.shared.exception.BusinessException;

import java.util.Scanner;

public class EnrollmentMenu {

    private final EnrollmentService enrollmentService;
    private final ConsoleUtils console;

    public EnrollmentMenu(EnrollmentService enrollmentService, Scanner scanner) {
        this.enrollmentService = enrollmentService;
        this.console = new ConsoleUtils(scanner);
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Enrollment Menu ---");
            System.out.println("1. Create Enrollment");
            System.out.println("2. Find By Id");
            System.out.println("3. List All");
            System.out.println("4. Cancel Enrollment");
            System.out.println("5. Delete Enrollment");
            System.out.println("0. Back");

            int option = console.readInt("Select an option");

            switch (option) {
                case 1 -> create();
                case 2 -> findById();
                case 3 -> listAll();
                case 4 -> cancel();
                case 5 -> delete();
                case 0 -> back = true;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void create() {
        try {
            Long studentId = console.readLong("Student id");
            Long courseId = console.readLong("Course id");

            EnrollmentRequestDTO dto = new EnrollmentRequestDTO(studentId, courseId);
            EnrollmentResponseDTO created = enrollmentService.create(dto);
            System.out.println("Enrollment created: " + created);
        } catch (BusinessException | IllegalArgumentException e) {
            console.printError(e.getMessage());
        }
    }

    private void findById() {
        try {
            Long id = console.readLong("Enrollment id");
            EnrollmentResponseDTO enrollment = enrollmentService.findById(id);
            System.out.println(enrollment);
        } catch (BusinessException e) {
            console.printError(e.getMessage());
        }
    }

    private void listAll() {
        var enrollments = enrollmentService.findAll();
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments registered.");
            return;
        }
        enrollments.forEach(System.out::println);
    }

    private void cancel() {
        try {
            Long id = console.readLong("Enrollment id to cancel");
            EnrollmentResponseDTO cancelled = enrollmentService.cancel(id);
            System.out.println("Enrollment cancelled: " + cancelled);
        } catch (BusinessException e) {
            console.printError(e.getMessage());
        }
    }

    private void delete() {
        try {
            Long id = console.readLong("Enrollment id to delete");
            enrollmentService.delete(id);
            System.out.println("Enrollment deleted.");
        } catch (BusinessException e) {
            console.printError(e.getMessage());
        }
    }
}
