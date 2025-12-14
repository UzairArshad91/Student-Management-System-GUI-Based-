package src.view;

import src.model.RecordList;
import src.model.course.Course;
import src.model.student.Student;
import src.model.result.ResultEntry;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ViewCourseReportGUI extends JFrame {

    private RecordList<Student> students;
    private RecordList<Course> courses;

    public ViewCourseReportGUI(RecordList<Student> students, RecordList<Course> courses) {
        this.students = students;
        this.courses = courses;

        setTitle("View Course Report");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel courseLabel = new JLabel("Enter Course Code:");
        JTextField courseField = new JTextField();
        JButton viewBtn = new JButton("View Report");

        add(courseLabel);
        add(courseField);
        add(new JLabel());
        add(viewBtn);

        viewBtn.addActionListener(e -> {
            String courseCode = courseField.getText().trim();
            if (courseCode.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a course code!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Course course = courses.findById(courseCode);
            if (course == null) {
                JOptionPane.showMessageDialog(this, "Course not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            List<String> reportLines = new ArrayList<>();
            double highest = -1;
            double lowest = 101;
            double total = 0;
            int count = 0;

            for (Student s : students.getAll()) {
                for (ResultEntry entry : s.getTranscript().getResults()) {
                    if (entry.getCourse().getCourseCode().equalsIgnoreCase(courseCode)) {
                        double marks = entry.getMarksObtained();
                        reportLines.add(s.getName() + " (" + s.getStudentID() + "): " + marks + " → " + entry.getLetterGrade());
                        if (marks > highest) highest = marks; //mark student marks as highest among all in course
                        if (marks < lowest) lowest = marks; //mark student marks as lowest among all in course
                        total += marks;//total marks of all students summed
                        count++;//total students.   they both will calculat avg
                    }
                }
            }

            if (count == 0) {
                reportLines.add("No students enrolled in this course yet.");
            } else {
                reportLines.add("\nHighest Marks: " + highest);
                reportLines.add("Lowest Marks : " + lowest);
                reportLines.add("Average Marks: " + (total / count));
            }

            JTextArea text = new JTextArea(String.join("\n", reportLines));
            text.setEditable(false);

            text.setFont(new Font("Ariel", Font.PLAIN, 14));

            JFrame reportFrame = new JFrame("Course Report: " + course.getTitle());
            reportFrame.setSize(600, 500);
            reportFrame.add(new JScrollPane(text));
            reportFrame.setLocationRelativeTo(null);
            reportFrame.setVisible(true);
        });

        setVisible(true);
    }
}
