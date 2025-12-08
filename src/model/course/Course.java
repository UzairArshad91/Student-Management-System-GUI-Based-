// src/course/Course.java
package src.model.course;

import java.io.Serializable;

public class
Course implements Serializable {
    private final String courseCode;
    private final String title;
    private final int creditHours;
    private CourseInstructor courseInstructor;
    private static int totalCourses = 0;

    public Course(String courseCode, String title, int creditHours, CourseInstructor instructor) {
        this.courseCode = courseCode;
        this.title = title;
        this.creditHours = creditHours;
        this.courseInstructor = instructor;
        totalCourses++;
    }

    // Getters
    public String getCourseCode() { return courseCode; }
    public String getTitle() { return title; }
    public int getCreditHours() { return creditHours; }
    public CourseInstructor getCourseInstructor() { return courseInstructor; }
    public static int getTotalCourses() { return totalCourses; }

    public static void resetTotalCourses(int value) {
        totalCourses = value;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%d CH) | %s", courseCode, title, creditHours, courseInstructor);
    }
}