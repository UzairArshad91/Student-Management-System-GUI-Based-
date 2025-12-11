package src.view;

import src.model.RecordList;
import src.model.course.Course;
import src.model.student.Student;
import src.model.result.ResultCalculator;

import javax.swing.*;
import java.awt.*;

public class StatisticsGUI extends JFrame {

    public StatisticsGUI(RecordList<Student> students, RecordList<Course> courses) {
        setTitle("Global Statistics");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 1, 10, 10));
        setResizable(false);

        JLabel totalStudentsLbl = new JLabel("Total Students: " + Student.getTotalStudents());
        JLabel totalCoursesLbl = new JLabel("Total Courses: " + Course.getTotalCourses());
        JLabel passMarksLbl = new JLabel("Pass Marks: " + ResultCalculator.PASS_MARKS);

        totalStudentsLbl.setHorizontalAlignment(SwingConstants.CENTER);
        totalCoursesLbl.setHorizontalAlignment(SwingConstants.CENTER);
        passMarksLbl.setHorizontalAlignment(SwingConstants.CENTER);

        add(totalStudentsLbl);
        add(totalCoursesLbl);
        add(passMarksLbl);

        setVisible(true);
    }
}
