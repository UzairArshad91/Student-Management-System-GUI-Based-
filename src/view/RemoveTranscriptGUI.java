package src.view;

import src.model.RecordList;
import src.model.course.Course;
import src.model.student.Student;

import javax.swing.*;
import java.awt.*;

public class RemoveTranscriptGUI extends JFrame {

    public RemoveTranscriptGUI(RecordList<Student> students, RecordList<Course> courses) {

        setTitle("Remove Transcript Entry");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        JLabel studentIdLbl = new JLabel("Student ID:");
        JTextField studentIdField = new JTextField();

        JLabel courseCodeLbl = new JLabel("Course Code:");
        JTextField courseCodeField = new JTextField();

        JButton removeBtn = new JButton("Remove Entry");

        add(studentIdLbl);
        add(studentIdField);
        add(courseCodeLbl);
        add(courseCodeField);
        add(new JLabel());
        add(removeBtn);

        removeBtn.addActionListener(e -> {
            String studentId = studentIdField.getText().trim(); //asking for student id
            String courseCode = courseCodeField.getText().trim(); //asking for course id

            if (studentId.isEmpty() || courseCode.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled!");
                return;
            }

            Student student = students.findById(studentId);
            if (student == null) {
                JOptionPane.showMessageDialog(this, "Student ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }//checking if student exist

            boolean removed = student.getTranscript().removeResultEntry(courseCode);
            //this method will only run if student  is enrolled in that course. else it will give false return

            if (removed) {
                new src.model.DataStore<Student>().saveToFile("students.dat", students.getAll());
                JOptionPane.showMessageDialog(this, "Transcript entry removed successfully!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Course not found in student's transcript!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setVisible(true);
    }
}
