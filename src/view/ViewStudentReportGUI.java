package src.view;

import src.model.RecordList;
import src.model.student.Student;

import javax.swing.*;
import java.awt.*;

public class ViewStudentReportGUI extends JFrame {

    private RecordList<Student> students;

    public ViewStudentReportGUI(RecordList<Student> students) {
        this.students = students;

        setTitle("View Student Report");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Components
        JLabel idLabel = new JLabel("Enter Student ID:");
        JTextField idField = new JTextField();
        JButton viewBtn = new JButton("View Report");

        add(idLabel);
        add(idField);
        add(new JLabel()); // empty space
        add(viewBtn);

        // Button action
        viewBtn.addActionListener(e -> {
            String studentID = idField.getText().trim();
            if (studentID.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a student ID!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Student student = students.findById(studentID);
            if (student == null) {
                JOptionPane.showMessageDialog(this, "Student not found!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                JTextArea text = new JTextArea(student.displayResults());//will simply call studnet class method to disply results
                text.setEditable(false);

                text.setFont(new Font("Ariel", Font.PLAIN, 14));

                // Show in a scrollable window
                JFrame reportFrame = new JFrame("Student Report: " + student.getName());
                reportFrame.setSize(600, 500);
                reportFrame.add(new JScrollPane(text));
                reportFrame.setLocationRelativeTo(null);
                reportFrame.setVisible(true);
            }
        });

        setVisible(true);
    }
}