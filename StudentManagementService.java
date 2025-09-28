package com.sms.service;

import com.sms.model.Course;
import com.sms.model.Grade;
import com.sms.model.Student;

import java.util.Scanner;

public class StudentManagementService {

    private static final int MAX_STUDENTS = 100;
    private static final int MAX_COURSES = 50;
    private static final int MAX_GRADES = 1000;

    private static Student[] students = new Student[MAX_STUDENTS];
    private static Course[] courses = new Course[MAX_COURSES];
    private static Grade[] grades = new Grade[MAX_GRADES];
    private static int studentCount = 0;
    private static int courseCount = 0;
    private static int gradeCount = 0;

    private static Scanner scanner = new Scanner(System.in);

    public void addStudent() {
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Maximum number of students reached.");
            return;
        }

        System.out.print("Enter Student ID: ");
        int studentId = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Enter Student Name: ");
        String studentName = scanner.nextLine();
        students[studentCount++] = new Student(studentId, studentName);
        System.out.println("Student added successfully.");
    }

    public void addCourse() {
        if (courseCount >= MAX_COURSES) {
            System.out.println("Maximum number of courses reached.");
            return;
        }

        System.out.print("Enter Course ID: ");
        int courseId = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Enter Course Title: ");
        String courseTitle = scanner.nextLine();
        courses[courseCount++] = new Course(courseId, courseTitle);
        System.out.println("Course added successfully.");
    }



    public void recordGrade() {
        if (studentCount == 0) {
            System.out.println("No students available. Please add a student first.");
            return;
        }

        if (courseCount == 0) {
            System.out.println("No courses available. Please add a course first.");
            return;
        }

        System.out.print("Enter Student ID: ");
        int studentId = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Enter Course ID: ");
        int courseId = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Enter Grade (A/B/C/F): ");
        String grade = scanner.nextLine();

        // Validate student and course IDs
        boolean studentExists = false;
        boolean courseExists = false;

        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId() == studentId) {
                studentExists = true;
                break;
            }
        }

        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCourseId() == courseId) {
                courseExists = true;
                break;
            }
        }

        if (!studentExists) {
            System.out.println("Student with ID " + studentId + " not found.");
            return;
        }

        if (!courseExists) {
            System.out.println("Course with ID " + courseId + " not found.");
            return;
        }

        // Record grade
        grades[gradeCount++] = new Grade(studentId, courseId, grade);
        System.out.println("Grade recorded successfully.");
    }

    public void viewStudentInformation() {
        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        System.out.print("Enter Student ID to view information: ");
        int studentId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        // Find student and display information
        boolean found = false;
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId() == studentId) {
                System.out.println("Student ID: " + students[i].getStudentId());
                System.out.println("Student Name: " + students[i].getStudentName());

                // Display enrolled courses and grades
                System.out.println("Enrolled Courses:");
                for (int j = 0; j < gradeCount; j++) {
                    if (grades[j].getStudentId() == studentId) {
                        for (int k = 0; k < courseCount; k++) {
                            if (courses[k].getCourseId() == grades[j].getCourseId()) {
                                System.out.println("- " + courses[k].getCourseTitle() + ": " + grades[j].getGrade());
                                break;
                            }
                        }
                    }
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student with ID " + studentId + " not found.");
        }
    }
}