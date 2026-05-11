package org.example;

import java.util.*;
import org.example.model.*;
import org.example.service.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        IStudentService studentService = new StudentServiceImplementation();
        CourseRegistration courseRegistration = new CourseRegistration();
        InstructorRegistration instructorRegistration = new InstructorRegistration();
        SectionService sectionService = new SectionService();
        ITuitionService tuitionService = new TuitionServiceImpl();

        Course dummyCourse = new Course(1, "Intro to IT", "IT");
        Section itSection = new Section("BSIT-1A", dummyCourse, 3);

        boolean running = true;

        while (running) {
            System.out.println("\n======================================");
            System.out.println("===WELCOME TO THE ENROLLMENT SYSTEM===");
            System.out.println("======================================");
            System.out.println("[0] Exit\n[1] Student\n[2] Course\n[3] Instructor\n[4] Section & Enrollment\n[5] Tuition & Billing\n[6] All Data");
            System.out.print("Choice: ");

            int menuChoice = -1;
            try {
                menuChoice = scan.nextInt();
                scan.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input! Please enter a number.");
                scan.nextLine();
                continue;
            }

            switch (menuChoice) {
                case 1: handleStudentMenu(scan, studentService); break;
                case 2: handleCourseMenu(scan, courseRegistration); break;
                case 3: handleInstructorMenu(scan, instructorRegistration); break;
                case 4: handleEnrollmentMenu(scan, studentService, sectionService, itSection); break;
                case 5: handleTuitionMenu(scan, studentService, tuitionService); break;
                case 6:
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
        scan.close();
    }

    private static void handleEnrollmentMenu(Scanner scan, IStudentService studentService, SectionService sectionService, Section section) {
        System.out.println("\n=== SECTION MANAGEMENT (" + section.getSectionCode() + ") ===");
        System.out.println("Capacity: " + section.getEnrolledStudents().size() + "/" + section.getMaxCapacity());
        System.out.println("[1] Enroll Student\n[2] View Enrolled Students\n[0] Back");
        System.out.print("Choice: ");

        int choice = scan.nextInt();
        scan.nextLine();

        if (choice == 1) {
            System.out.print("Enter Student ID to enroll: ");
            int id = scan.nextInt(); scan.nextLine();

            Student student = studentService.getStudentList().stream()
                    .filter(s -> s.getID() == id).findFirst().orElse(null);

            if (student != null) {
                sectionService.enrollStudent(student, section);
            } else {
                System.out.println("Error: Student not found.");
            }
        } else if (choice == 2) {
            System.out.println("Students in " + section.getSectionCode() + ":");
            section.getEnrolledStudents().forEach(s -> System.out.println("- " + s.getName()));
        }
    }

    private static void handleTuitionMenu(Scanner scan, IStudentService studentService, ITuitionService tuitionService) {
        System.out.print("\nEnter Student ID for Billing: ");
        int id = scan.nextInt();
        scan.nextLine();

        Student student = studentService.getStudentList().stream()
                .filter(s -> s.getID() == id).findFirst().orElse(null);

        if (student != null) {
            double balance = tuitionService.calculateTuition(5, 500.00);
            System.out.println("Student: " + student.getName());
            System.out.println("Current Balance: " + balance);
            System.out.print("Enter Payment Amount: ");

            try {
                double payment = scan.nextDouble();
                scan.nextLine();
                tuitionService.processPayment(payment);
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid decimal amount.");
                scan.nextLine();
            }
        } else {
            System.out.println("Error: Student not found.");
        }
    }

    // --- CRUD Handlers (Student, Course, Instructor) stay the same as your previous version ---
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