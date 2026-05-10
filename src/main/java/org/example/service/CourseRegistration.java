package org.example.service;

import java.util.ArrayList;
import java.util.List; // Added for best practice
import org.example.model.Course;

public class CourseRegistration {
    // Fixed syntax: added <Course> to the diamond operator
    private ArrayList<Course> courseList = new ArrayList<>();

    // ADD THIS GETTER: Allows Main.java to check if list is empty before asking for ID
    public List<Course> getCourseList() {
        return this.courseList;
    }

    public void saveCourse(Course course) {
        courseList.add(course);
        System.out.println("Course saved successfully!");
    }

    public void displayAllCourse() {
        if (courseList.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            for (Course c : courseList) {
                System.out.println("ID: " + c.getCourseID() + " | Name: " + c.getCourseName() + " | Program: " + c.getProgram());
            }
        }
    }

    public void updateCourse(Course course) {
        // Guard Clause
        if (courseList.isEmpty()) {
            return;
        }
        for (int i = 0; i < courseList.size(); i++) {
            if (courseList.get(i).getCourseID() == course.getCourseID()) {
                courseList.set(i, course);
                System.out.println("Course updated successfully.");
                return;
            }
        }
        System.out.println("Course ID not found.");
    }

    public void deleteCourse(Course course) {
        // Guard Clause
        if (courseList.isEmpty()) {
            return;
        }
        boolean removed = courseList.removeIf(c -> c.getCourseID() == course.getCourseID());
        if (removed) {
            System.out.println("Course deleted successfully.");
        } else {
            System.out.println("Course ID not found.");
        }
    }
}