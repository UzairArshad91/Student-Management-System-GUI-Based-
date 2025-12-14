// src/student/Student.java
package src.model.student;

import src.model.course.Course;
import src.model.result.Transcript;
import src.model.result.ResultCalculator;
import java.io.Serializable;

public abstract class Student implements ResultCalculator, Serializable {
    protected String studentID, name, program;
    protected Transcript transcript = new Transcript(this);
    private static int totalStudents = 0;
    public static final int maxCreditHour = 13;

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

    public void setName(String name) { this.name = name; }
    public void setProgram(String program) { this.program = program; }

    public static void resetTotalStudents(int value) {
        totalStudents = value;
    }
//same as couses. without this mthod total student will show as 0

    public double calculateGPA() {
        if (transcript.getResults().isEmpty()) return 0.0;

        double totalPoints = 0.0;
        int totalCredits = 0;

        for (var entry : transcript.getResults()) {
            totalPoints += entry.getGradePoint() * entry.getCourse().getCreditHours();
            totalCredits += entry.getCourse().getCreditHours();
        }

        return totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
    }


    public abstract void enrollInCourse(Course course, double marks);  // renamed for clarity
    public abstract String displayResults();

    public boolean hasPassed() {
        if (transcript == null || transcript.getResults().isEmpty()) {
            return false;
        }
        return calculatePercentage() >= ResultCalculator.passMarks;
    }

    public boolean canAddCourse(Course course) {
        int currentCredits = transcript.getTotalCreditHours(); // use Transcript method
        return (currentCredits + course.getCreditHours() <= maxCreditHour);
    }


    @Override public String toString() {
        return String.format("%s | %s | %s", studentID, name, program);
    }
}