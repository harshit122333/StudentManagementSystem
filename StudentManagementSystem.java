package com.sms.main;

import com.sms.service.StudentManagementService;

import java.util.Scanner;


public class StudentManagementSystem {


    public static void main(String[] args) {
        boolean exit = false;
        Scanner scanner = new Scanner(System.in);
        StudentManagementService studentManagementService = new StudentManagementService();
        while (!exit) {
            System.out.println("Welcome to Student Management System");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Record Grade");
            System.out.println("4. View Student Information");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    studentManagementService.addStudent();
                    break;
                case 2:
                    studentManagementService.addCourse();
                    break;

                case 3:
                    studentManagementService.recordGrade();
                    break;
                case 4:
                    studentManagementService.viewStudentInformation();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Exiting Student Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 6.");
            }
        }
        scanner.close();
    }
}