// src/result/ResultEntry.java
package src.model.result;

import src.model.course.Course;
import java.io.Serializable;

public class ResultEntry implements Serializable {
    private Course course;
    private double marksObtained;

    public ResultEntry(Course course, double marksObtained) {
        this.course = course;
        this.marksObtained = marksObtained;
    }

    public Course getCourse() { return course; }
    public double getMarksObtained() { return marksObtained; }
    public void setMarksObtained(double marksObtained) { this.marksObtained = marksObtained; }

    // GPA Scale (4.0)
    public double getGradePoint() {
        if (marksObtained >= 90) return 4.0;
        if (marksObtained >= 85) return 3.7;
        if (marksObtained >= 80) return 3.3;
        if (marksObtained >= 75) return 3.0;
        if (marksObtained >= 70) return 2.7;
        if (marksObtained >= 65) return 2.3;
        if (marksObtained >= 60) return 2.0;
        if (marksObtained >= 55) return 1.7;
        if (marksObtained >= 50) return 1.0;
        return 0.0;
    }

    public String getLetterGrade() {
        if (marksObtained >= 90) return "A+";
        if (marksObtained >= 85) return "A";
        if (marksObtained >= 80) return "A-";
        if (marksObtained >= 75) return "B+";
        if (marksObtained >= 70) return "B";
        if (marksObtained >= 65) return "B-";
        if (marksObtained >= 60) return "C+";
        if (marksObtained >= 55) return "C";
        if (marksObtained >= 50) return "D";
        return "F";
    }

    //i have 0 fkin clue why i created this but DO NOT DELETE THIS PLS
    public boolean isPassed() {
        return marksObtained >= ResultCalculator.passMarks;
    }
}