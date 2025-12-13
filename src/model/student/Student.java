// src/student/Student.java
package src.model.student;

import src.model.course.Course;
import src.model.result.Transcript;
import src.model.result.ResultCalculator;
import java.io.Serializable;

public abstract class Student implements ResultCalculator, Serializable {
    protected String studentID, name, program;
    protected Transcript transcript = new Transcript();
    private static int totalStudents = 0;

    public Student(String studentID, String name, String program) {
        this.studentID = studentID;
        this.name = name;
        this.program = program;
        totalStudents++;
    }

    public String getStudentID() { return studentID; }
    public String getName() { return name; }
    public String getProgram() { return program; }
    public Transcript getTranscript() { return transcript; }
    public static int getTotalStudents() { return totalStudents; }

    public static void resetTotalStudents(int value) {
        totalStudents = value;
    }


    public abstract void enrollInCourse(Course course, double marks);  // renamed for clarity
    public abstract String displayResults();

    public boolean hasPassed() {
        if (transcript == null || transcript.getResults().isEmpty()) {
            return false;
        }
        return calculatePercentage() >= ResultCalculator.passMarks;
    }


    @Override public String toString() {
        return String.format("%s | %s | %s", studentID, name, program);
    }
}