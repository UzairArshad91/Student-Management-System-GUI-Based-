package src;// src/Main.java
import src.model.course.Course;
import src.model.course.CourseInstructor;
import src.model.student.*;
import src.model.RecordList;
import src.model.DataStore;
import java.io.*;

//updated 8/12/25 4:00

public class Main {
    public static RecordList<Student> students = new RecordList<>();
    public static RecordList<Course> courses = new RecordList<>();

    public static void main(String[] args) {
        DataStore<Student> studentStore = new DataStore<>();
        DataStore<Course> courseStore = new DataStore<>();

        // Load students and courses from .dat files
        for (Student s : studentStore.loadFromFile("students.dat")) {
            students.add(s);
        }
        for (Course c : courseStore.loadFromFile("courses.dat")) {
            courses.add(c);
        }

        Student.resetTotalStudents(students.size());
        Course.resetTotalCourses(courses.size());

        if (students.isEmpty() || courses.isEmpty()) {
            System.out.println("No data found. Please add students and courses first.");
        }


//        if (students.isEmpty() || courses.isEmpty()) {
//            System.out.println("No data found. Creating sample data...");
//
//            loadSampleData(); // populate the lists
//
//            // Save the sample data to .dat files
//            studentStore.saveToFile("students.dat", students.getAll());
//            courseStore.saveToFile("courses.dat", courses.getAll());
//
//            System.out.println("Sample data saved to students.dat and courses.dat");
//        }



        // TEST DISPLAY
        System.out.println("=== STUDENT RESULT MANAGEMENT SYSTEM ===\n");
        System.out.println("Total Students: " + Student.getTotalStudents());
        System.out.println("Total Courses : " + Course.getTotalCourses() + "\n");

        for (Student s : students.getAll()) {
            System.out.println(s.displayResults());
        }
    }

//    public static void loadSampleData() {
//        // Instructors
//        CourseInstructor drAhmed = new CourseInstructor("Dr. Ahmed Khan", "PhD Physics");
//        CourseInstructor profSara = new CourseInstructor("Prof. Sara Ali", "PhD Chemistry");
//        CourseInstructor drHassan = new CourseInstructor("Dr. Hassan Raza", "PhD Mathematics");
//
//        // Courses
//        Course phy101 = new Course("PHY101", "Physics I", 3, drAhmed);
//        Course chem101 = new Course("CHEM101", "Chemistry", 4, profSara);
//        Course math101 = new Course("MATH101", "Calculus I", 3, drHassan);
//        Course eng201 = new Course("ENG201", "Digital Logic Design", 3, new CourseInstructor("Dr. Fatima", "PhD Electronics"));
//
//        courses.add(phy101);
//        courses.add(chem101);
//        courses.add(math101);
//        courses.add(eng201);
//
//        // Students
//        ScienceStudent ali = new ScienceStudent("BSCS-001", "Ali Raza", "BS Computer Science");
//        ali.enrollInCourse(phy101, 88);
//        ali.enrollInCourse(chem101, 92);
//        ali.enrollInCourse(math101, 85);
//
//        EngineeringStudent sara = new EngineeringStudent("BSSE-002", "Sara Khan", "BS Software Engineering");
//        sara.enrollInCourse(phy101, 75);
//        sara.enrollInCourse(eng201, 91);
//        sara.enrollInCourse(math101, 78);
//
//        ArtsStudent zain = new ArtsStudent("BA-003", "Zain Ahmed", "BA English");
//        zain.enrollInCourse(new Course("ENG101", "English Literature", 3, new CourseInstructor("Prof. Ayesha", "MA English")), 96);
//
//        students.add(ali);
//        students.add(sara);
//        students.add(zain);
//    }
}