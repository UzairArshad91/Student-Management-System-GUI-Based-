// src/course/Course.java
package src.model.course;

import java.io.Serializable;

public class Course implements Serializable {
    private final String courseCode;
    private String title;
    private  int creditHours;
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

    public void setTitle(String title) { this.title = title; }
    public void setCreditHours(int creditHours) { this.creditHours = creditHours; }
    public void setCourseInstructor(CourseInstructor courseInstructor) { this.courseInstructor = courseInstructor; }

    //reset is imp else it will show 0 total courses every time
    public static void resetTotalCourses(int value) {
        totalCourses = value;
    }

    public String toString() {
        return String.format(
                "%-10s %-30.30s %5d CH  |  %s",
                courseCode,
                title,
                creditHours,
                courseInstructor
        );
    }

}