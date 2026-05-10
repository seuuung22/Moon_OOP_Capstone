package org.example;

import java.util.*;
import java.util.List;
import org.example.model.Course;
import org.example.model.Student;
import org.example.model.Instructor;
import org.example.model.Person;
import org.example.service.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        IStudentService studentService = new StudentServiceImplementation();
        CourseRegistration courseRegistration = new CourseRegistration();
        InstructorRegistration instructorRegistration = new InstructorRegistration();

        boolean running = true;

        while (running) {
            System.out.println("\n======================================");
            System.out.println("===WELCOME TO THE ENROLLMENT SYSTEM===");
            System.out.println("======================================");
            System.out.println("[0] Exit");
            System.out.println("[1] Student Menu");
            System.out.println("[2] Course Menu");
            System.out.println("[3] Instructor Menu");
            System.out.println("[4] View All Data");
            System.out.print("Choice: ");

            int menuChoice = -1;
            try {
                if (scan.hasNextInt()) {
                    menuChoice = scan.nextInt();
                    scan.nextLine();
                } else {
                    scan.nextLine();
                }
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (menuChoice) {
                case 1:
                    handleStudentMenu(scan, studentService);
                    break;
                case 2:
                    handleCourseMenu(scan, courseRegistration);
                    break;
                case 3:
                    handleInstructorMenu(scan, instructorRegistration);
                    break;
                case 4:
                    System.out.println("\n--- SYSTEM WIDE DATA REPORT ---");
                    studentService.displayAllStudent();
                    courseRegistration.displayAllCourse();
                    instructorRegistration.displayAllInstructor();
                    break;
                case 0:
                    System.out.println("Exiting System...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        }

        System.out.println("\n--- TASK DEMONSTRATION (Polymorphism) ---");
        Person demoInstructor = new Instructor(99, "Dr. Smith", "Computer Science");
        Person demoStudent = new Student(101, "Seung", "IT");
        demoInstructor.mainTask();
        demoStudent.mainTask();

        scan.close();
    }

    private static void handleStudentMenu(Scanner scan, IStudentService studentService) {
        boolean studentMenu = true;
        while (studentMenu) {
            System.out.println("\n=== STUDENT MANAGEMENT ===");
            System.out.println("[0] Back [1] Add [2] Display [3] Update [4] Delete");
            System.out.print("Choice: ");
            int choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ID: "); int id = scan.nextInt(); scan.nextLine();
                    System.out.print("Name: "); String name = scan.nextLine();
                    System.out.print("Program: "); String program = scan.nextLine();
                    studentService.saveStudent(new Student(id, name, program));
                    break;
                case 2:
                    studentService.displayAllStudent();
                    break;
                case 3:
                case 4:
                    if (studentService.getStudentList().isEmpty()) {
                        System.out.println("Error: No students registered yet.");
                    } else if (choice == 3) {
                        System.out.print("ID to update: "); int uid = scan.nextInt(); scan.nextLine();
                        System.out.print("New Name: "); String uname = scan.nextLine();
                        System.out.print("New Program: "); String uprog = scan.nextLine();
                        studentService.updateStudent(new Student(uid, uname, uprog));
                    } else {
                        System.out.print("ID to delete: "); int did = scan.nextInt(); scan.nextLine();
                        studentService.delete(new Student(did, "", ""));
                    }
                    break;
                case 0:
                    studentMenu = false;
                    break;
            }
        }
    }

    private static void handleCourseMenu(Scanner scan, CourseRegistration courseReg) {
        boolean courseMenu = true;
        while (courseMenu) {
            System.out.println("\n=== COURSE MANAGEMENT ===");
            System.out.println("[0] Back [1] Add [2] Display [3] Update [4] Delete");
            System.out.print("Choice: ");
            int choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ID: "); int id = scan.nextInt(); scan.nextLine();
                    System.out.print("Name: "); String name = scan.nextLine();
                    System.out.print("Program: "); String program = scan.nextLine();
                    courseReg.saveCourse(new Course(id, name, program));
                    break;
                case 2:
                    courseReg.displayAllCourse();
                    break;
                case 3:
                case 4:
                    if (courseReg.getCourseList().isEmpty()) {
                        System.out.println("Error: No courses available.");
                    } else if (choice == 3) {
                        System.out.print("ID to update: "); int uid = scan.nextInt(); scan.nextLine();
                        System.out.print("New Name: "); String uname = scan.nextLine();
                        System.out.print("New Program: "); String uprog = scan.nextLine();
                        courseReg.updateCourse(new Course(uid, uname, uprog));
                    } else {
                        System.out.print("ID to delete: "); int did = scan.nextInt(); scan.nextLine();
                        courseReg.deleteCourse(new Course(did, "", ""));
                    }
                    break;
                case 0:
                    courseMenu = false;
                    break;
            }
        }
    }

    private static void handleInstructorMenu(Scanner scan, InstructorRegistration instrReg) {
        boolean instrMenu = true;
        while (instrMenu) {
            System.out.println("\n=== INSTRUCTOR MANAGEMENT ===");
            System.out.println("[0] Back [1] Add [2] Display [3] Update [4] Delete");
            System.out.print("Choice: ");
            int choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ID: "); int id = scan.nextInt(); scan.nextLine();
                    System.out.print("Name: "); String name = scan.nextLine();
                    System.out.print("Specialization: "); String spec = scan.nextLine();
                    instrReg.saveInstructor(new Instructor(id, name, spec));
                    break;
                case 2:
                    instrReg.displayAllInstructor();
                    break;
                case 3:
                case 4:
                    if (instrReg.getInstructorList().isEmpty()) {
                        System.out.println("Error: No instructors registered.");
                    } else if (choice == 3) {
                        System.out.print("ID to update: "); int uid = scan.nextInt(); scan.nextLine();
                        System.out.print("New Name: "); String uname = scan.nextLine();
                        System.out.print("New Specialization: "); String uspec = scan.nextLine();
                        instrReg.updateInstructor(new Instructor(uid, uname, uspec));
                    } else {
                        System.out.print("ID to delete: "); int did = scan.nextInt(); scan.nextLine();
                        instrReg.deleteInstructor(new Instructor(did, "", ""));
                    }
                    break;
                case 0:
                    instrMenu = false;
                    break;
            }
        }
    }
}