// src/result/Transcript.java
package src.model.result;

import src.model.course.Course;
import src.model.student.Student;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Transcript implements Serializable {
    private List<ResultEntry> results = new ArrayList<>();
    private Student student;

    public Transcript(Student student){
        this.student=student;
    }
    public void addResultEntry(Course course, double marks) {
        results.add(new ResultEntry(course, marks));
    }

    public List<ResultEntry> getResults() {
        return new ArrayList<>(results);
    }

    public double getGPA() {
        return student.calculateGPA();
    }

    //student must have calculateGPA method so calculation will be done there but thru here

    public double getTotalMarks() {
            double total = 0.0;
            for (ResultEntry r : results) {
                total += r.getMarksObtained();
            }
            return total;
    }

    //will access every entry and calculate marks in total

    public double getPercentage() {
        if (results.isEmpty()) return 0.0;

        double weightedSum = 0.0;
        int totalCredits = 0;

        for (ResultEntry re : results) {
            weightedSum += re.getMarksObtained() * re.getCourse().getCreditHours();
            totalCredits += re.getCourse().getCreditHours();
        }

        return totalCredits == 0 ? 0.0 : weightedSum / totalCredits;
    }


    public String getOverallGrade() {
        double p = getPercentage();
        if (p >= 90) return "A+";
        if (p >= 85) return "A";
        if (p >= 80) return "A-";
        if (p >= 75) return "B+";
        if (p >= 70) return "B";
        if (p >= 65) return "B-";
        if (p >= 60) return "C+";
        if (p >= 55) return "C";
        if (p >= 50) return "D";
        return "F";
    }

    //this will match course code if yes will remve entry. removeIf built in
    public boolean removeResultEntry(String courseCode) {
        return results.removeIf(r -> r.getCourse().getCourseCode().equalsIgnoreCase(courseCode));
    }

    public int getTotalCreditHours() {
        int total = 0;
        for (ResultEntry r : results) {
            total += r.getCourse().getCreditHours();
        }
        return total;
    }

}