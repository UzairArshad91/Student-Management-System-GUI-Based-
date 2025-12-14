package src.view;

import src.model.RecordList;
import src.model.course.Course;
import src.model.student.Student;

import javax.swing.*;
import java.awt.*;

public class AddTranscriptGUI extends JFrame {

    public AddTranscriptGUI(RecordList<Student> students, RecordList<Course> courses) {

        setTitle("Add/Update Transcript Entry");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        JLabel studentIdLbl = new JLabel("Student ID:");
        JTextField studentIdField = new JTextField();

        JLabel courseCodeLbl = new JLabel("Course Code:");
        JTextField courseCodeField = new JTextField();

        JLabel marksLbl = new JLabel("Marks:");
        JTextField marksField = new JTextField();

        JButton addBtn = new JButton("Add / Update Transcript");

        add(studentIdLbl);
        add(studentIdField);
        add(courseCodeLbl);
        add(courseCodeField);
        add(marksLbl);
        add(marksField);
        add(new JLabel());
        add(addBtn);

        addBtn.addActionListener(e -> {
            String studentId = studentIdField.getText().trim();
            String courseCode = courseCodeField.getText().trim();
            String marksText = marksField.getText().trim();

            if (studentId.isEmpty() || courseCode.isEmpty() || marksText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled!");
                return;
            }

            try {
                double marks = Double.parseDouble(marksText);

                if (marks < 0 || marks > 100) {
                    JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100!");
                    return;
                }

                // ---- Find Student ----
                Student selectedStudent = null;
                for (Student s : students.getAll()) {
                    if (s.getStudentID().equalsIgnoreCase(studentId)) {
                        selectedStudent = s;
                        break;
                    }//finding student
                }

                if (selectedStudent == null) {
                    JOptionPane.showMessageDialog(this, "Student ID not found!");
                    return;
                }

                // ---- Find Course ----
                Course selectedCourse = null;
                for (Course c : courses.getAll()) {
                    if (c.getCourseCode().equalsIgnoreCase(courseCode)) {
                        selectedCourse = c;
                        break;
                    }//finding course
                }

                if (selectedCourse == null) {
                    JOptionPane.showMessageDialog(this, "Course code not found!");
                    return;
                }


                boolean updated = false; //var automatically determine data type according to retunr value
                for (var entry : selectedStudent.getTranscript().getResults()) {
                    if (entry.getCourse().getCourseCode().equalsIgnoreCase(courseCode)) {
                        entry.setMarksObtained(marks);
                        updated = true;
                        break;
                    }//this method check whether said student already has marks in said course or not
                    //if yes then it will  update marks rather than addiing a new trasncript to student
                }

                if (!updated) {
                    if (!selectedStudent.canAddCourse(selectedCourse)) {
                        JOptionPane.showMessageDialog(this,
                                "Adding this course exceeds the max allowed credit hours (" + Student.maxCreditHour + ")",
                                "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }//will chekc for amx credit hour limit reached

                    selectedStudent.enrollInCourse(selectedCourse, marks);
                }


                // Save to file
                new src.model.DataStore<Student>().saveToFile("students.dat", students.getAll());

                JOptionPane.showMessageDialog(this,
                        updated ? "Marks updated successfully!" : "Transcript added successfully!");
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid marks input!");
            }
        });




        setVisible(true);
    }
}
