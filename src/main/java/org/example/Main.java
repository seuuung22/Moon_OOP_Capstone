package org.example;

import java.util.*;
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
            System.out.println("[0] Exit \n[1] Student \n[2] Course \n[3] Instructor \n[4] All Data");
            System.out.print("Choice: ");

            int menuChoice = -1;
            try {
                menuChoice = scan.nextInt();
                scan.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input! Please enter a number (0-4).");
                scan.nextLine();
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
            System.out.println("[0] Back \n[1] Add \n[2] Display \n[3] Update \n[4] Delete");
            System.out.print("Choice: ");

            int choice;
            try {
                choice = scan.nextInt();
                scan.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid choice. Use numbers only.");
                scan.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("ID: "); int id = scan.nextInt(); scan.nextLine();
                        System.out.print("Name: "); String name = scan.nextLine();
                        System.out.print("Program: "); String program = scan.nextLine();
                        studentService.saveStudent(new Student(id, name, program));
                    } catch (InputMismatchException e) {
                        System.out.println("Error: ID must be a number.");
                        scan.nextLine();
                    }
                    break;
                case 2:
                    studentService.displayAllStudent();
                    break;
                case 3:
                case 4:
                    if (studentService.getStudentList().isEmpty()) {
                        System.out.println("Error: No students registered yet.");
                    } else if (choice == 3) {
                        try {
                            System.out.print("ID to update: "); int uid = scan.nextInt(); scan.nextLine();
                            System.out.print("New Name: "); String uname = scan.nextLine();
                            System.out.print("New Program: "); String uprog = scan.nextLine();
                            studentService.updateStudent(new Student(uid, uname, uprog));
                        } catch (InputMismatchException e) {
                            System.out.println("Error: Invalid numeric input.");
                            scan.nextLine();
                        }
                    } else {
                        try {
                            System.out.print("ID to delete: "); int did = scan.nextInt(); scan.nextLine();
                            studentService.delete(new Student(did, "", ""));
                        } catch (InputMismatchException e) {
                            System.out.println("Error: Invalid numeric input.");
                            scan.nextLine();
                        }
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
            System.out.println("[0] Back \n[1] Add \n[2] Display \n[3] Update \n[4] Delete");
            System.out.print("Choice: ");

            int choice;
            try {
                choice = scan.nextInt();
                scan.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid choice. Use numbers only.");
                scan.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("ID: "); int id = scan.nextInt(); scan.nextLine();
                        System.out.print("Name: "); String name = scan.nextLine();
                        System.out.print("Program: "); String program = scan.nextLine();
                        courseReg.saveCourse(new Course(id, name, program));
                    } catch (InputMismatchException e) {
                        System.out.println("Error: ID must be a number.");
                        scan.nextLine();
                    }
                    break;
                case 2:
                    courseReg.displayAllCourse();
                    break;
                case 3:
                case 4:
                    if (courseReg.getCourseList().isEmpty()) {
                        System.out.println("Error: No courses available.");
                    } else if (choice == 3) {
                        try {
                            System.out.print("ID to update: "); int uid = scan.nextInt(); scan.nextLine();
                            System.out.print("New Name: "); String uname = scan.nextLine();
                            System.out.print("New Program: "); String uprog = scan.nextLine();
                            courseReg.updateCourse(new Course(uid, uname, uprog));
                        } catch (InputMismatchException e) {
                            System.out.println("Error: Invalid numeric input.");
                            scan.nextLine();
                        }
                    } else {
                        try {
                            System.out.print("ID to delete: "); int did = scan.nextInt(); scan.nextLine();
                            courseReg.deleteCourse(new Course(did, "", ""));
                        } catch (InputMismatchException e) {
                            System.out.println("Error: Invalid numeric input.");
                            scan.nextLine();
                        }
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
            System.out.println("[0] Back \n[1] Add \n[2] Display \n[3] Update \n[4] Delete");
            System.out.print("Choice: ");

            int choice;
            try {
                choice = scan.nextInt();
                scan.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid choice. Use numbers only.");
                scan.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("ID: "); int id = scan.nextInt(); scan.nextLine();
                        System.out.print("Name: "); String name = scan.nextLine();
                        System.out.print("Specialization: "); String spec = scan.nextLine();
                        instrReg.saveInstructor(new Instructor(id, name, spec));
                    } catch (InputMismatchException e) {
                        System.out.println("Error: ID must be a number.");
                        scan.nextLine();
                    }
                    break;
                case 2:
                    instrReg.displayAllInstructor();
                    break;
                case 3:
                case 4:
                    if (instrReg.getInstructorList().isEmpty()) {
                        System.out.println("Error: No instructors registered.");
                    } else if (choice == 3) {
                        try {
                            System.out.print("ID to update: "); int uid = scan.nextInt(); scan.nextLine();
                            System.out.print("New Name: "); String uname = scan.nextLine();
                            System.out.print("New Specialization: "); String uspec = scan.nextLine();
                            instrReg.updateInstructor(new Instructor(uid, uname, uspec));
                        } catch (InputMismatchException e) {
                            System.out.println("Error: Invalid numeric input.");
                            scan.nextLine();
                        }
                    } else {
                        try {
                            System.out.print("ID to delete: "); int did = scan.nextInt(); scan.nextLine();
                            instrReg.deleteInstructor(new Instructor(did, "", ""));
                        } catch (InputMismatchException e) {
                            System.out.println("Error: Invalid numeric input.");
                            scan.nextLine();
                        }
                    }
                    break;
                case 0:
                    instrMenu = false;
                    break;
            }
        }
    }
}