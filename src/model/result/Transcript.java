// src/result/Transcript.java
package src.model.result;

import src.model.course.Course;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Transcript implements Serializable {
    private List<ResultEntry> results = new ArrayList<>();

    public void addResultEntry(Course course, double marks) {
        results.add(new ResultEntry(course, marks));
    }

    public List<ResultEntry> getResults() {
        return new ArrayList<>(results);
    }

    public double getGPA() {
        if (results.isEmpty()) return 0.0;
        double totalPoints = 0.0;
        int totalCredits = 0;
        for (ResultEntry re : results) {
            totalPoints += re.getGradePoint() * re.getCourse().getCreditHours();
            totalCredits += re.getCourse().getCreditHours();
        }
        return totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
    }

    public double getTotalMarks() {
        return results.stream().mapToDouble(ResultEntry::getMarksObtained).sum();
    }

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