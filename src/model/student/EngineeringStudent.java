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

        sb.append("\n===========================================================================\n\n");
        sb.append(String.format("%30s%n", program.toUpperCase() + " RESULT SHEET\n"));
        sb.append("===========================================================================\n\n");

        sb.append(String.format("%-20s : %s%n", "Student ID", studentID));
        sb.append(String.format("%-20s : %s%n", "Name", name));
        sb.append(String.format("%-20s : %s%n%n", "Program", program));

        sb.append(String.format("%-20s : %.1f%n", "Total Marks", calculateTotal()));
        sb.append(String.format("%-20s : %.1f%%%n", "Percentage", calculatePercentage()));
        sb.append(String.format("%-20s : %.2f%n", "GPA", transcript.getGPA()));
        sb.append(String.format("%-20s : %s%n", "Overall Grade", calculateGrade()));

        sb.append("---------------------------------------------------------------------------\n\n");

        sb.append(String.format(
                "%-10s %-25s %-10s %-10s %-8s %-6s%n",
                "Code", "Title", "Credits", "Marks", "Grade", "GPA"
        ));
        sb.append("---------------------------------------------------------------------------\n\n");

        for (var entry : transcript.getResults()) {
            Course c = entry.getCourse();

            sb.append(String.format(
                    "%-10s %-25.25s %-10d %-10.1f %-8s %-6.2f%n",
                    c.getCourseCode(),
                    c.getTitle(),
                    c.getCreditHours(),
                    entry.getMarksObtained(),
                    entry.getLetterGrade(),
                    entry.getGradePoint()
            ));
        }

        sb.append("\n===========================================================================\n\n");

        return sb.toString();
    }
}