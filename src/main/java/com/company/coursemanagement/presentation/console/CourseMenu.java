package com.company.coursemanagement.presentation.console;

import com.company.coursemanagement.application.dto.course.CourseRequestDTO;
import com.company.coursemanagement.application.dto.course.CourseResponseDTO;
import com.company.coursemanagement.application.service.CourseService;
import com.company.coursemanagement.shared.exception.BusinessException;

import java.util.Scanner;

public class CourseMenu {

    private final CourseService courseService;
    private final ConsoleUtils console;

    public CourseMenu(CourseService courseService, Scanner scanner) {
        this.courseService = courseService;
        this.console = new ConsoleUtils(scanner);
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Menu ---");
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
            String code = console.readString("Course code");
            String name = console.readString("Course name");
            String description = console.readString("Description");
            int maxCapacity = console.readInt("Max capacity");

            CourseRequestDTO dto = new CourseRequestDTO(code, name, description, maxCapacity);
            CourseResponseDTO created = courseService.create(dto);
            System.out.println("Course created: " + created);
        } catch (BusinessException | IllegalArgumentException e) {
            console.printError(e.getMessage());
        }
    }

    private void findById() {
        try {
            Long id = console.readLong("Course id");
            CourseResponseDTO course = courseService.findById(id);
            System.out.println(course);
        } catch (BusinessException e) {
            console.printError(e.getMessage());
        }
    }

    private void listAll() {
        var courses = courseService.findAll();
        if (courses.isEmpty()) {
            System.out.println("No courses registered.");
            return;
        }
        courses.forEach(System.out::println);
    }

    private void update() {
        try {
            Long id = console.readLong("Course id to update");
            String code = console.readString("Course code");
            String name = console.readString("Course name");
            String description = console.readString("Description");
            int maxCapacity = console.readInt("Max capacity");

            CourseRequestDTO dto = new CourseRequestDTO(code, name, description, maxCapacity);
            CourseResponseDTO updated = courseService.update(id, dto);
            System.out.println("Course updated: " + updated);
        } catch (BusinessException | IllegalArgumentException e) {
            console.printError(e.getMessage());
        }
    }

    private void delete() {
        try {
            Long id = console.readLong("Course id to delete");
            courseService.delete(id);
            System.out.println("Course deleted.");
        } catch (BusinessException e) {
            console.printError(e.getMessage());
        }
    }
}
