// src/student/ScienceStudent.java
package src.model.student;

import src.model.course.Course;

public class EngineeringStudent extends Student {

    public EngineeringStudent(String studentID, String name, String program) {
        super(studentID, name, program);
    }

    @Override
    public void enrollInCourse(Course course, double marks) {
        transcript.addResultEntry(course, marks);
    }

    @Override
    public double calculateTotal() {
        return transcript.getTotalMarks();
    }

    @Override
    public double calculatePercentage() {
        return transcript.getPercentage();
    }

    @Override
    public String calculateGrade() {
        return transcript.getOverallGrade();
    }

    @Override
    public String displayResults() {
        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════════════\n");
        sb.append("     ENGINEERING STUDENT RESULT SHEET\n");
        sb.append("════════════════════════════════════════\n");
        sb.append(this).append("\n");
        sb.append(String.format("GPA          : %.2f\n", transcript.getGPA()));
        sb.append(String.format("Total Marks  : %.1f\n", calculateTotal()));
        sb.append(String.format("Percentage   : %.1f%%\n", calculatePercentage()));
        sb.append("Overall Grade: ").append(calculateGrade()).append("\n\n");
        sb.append("─".repeat(40)).append("\n");
        sb.append("COURSE DETAILS:\n");
        sb.append("─".repeat(40)).append("\n");

        for (var entry : transcript.getResults()) {
            Course c = entry.getCourse();
            sb.append(String.format("%s\n", c));
            sb.append(String.format("   Marks: %.1f → %s (%.1f GP)\n\n",
                    entry.getMarksObtained(), entry.getLetterGrade(), entry.getGradePoint()));
        }
        sb.append("════════════════════════════════════════\n");
        return sb.toString();
    }
}