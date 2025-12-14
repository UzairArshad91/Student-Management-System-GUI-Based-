package src.view;

import src.model.RecordList;
import src.model.course.Course;
import src.model.course.CourseInstructor;

import javax.swing.*;
import java.awt.*;

public class AddCourseGUI extends JFrame {

    public AddCourseGUI(RecordList<Course> courses) {
        setTitle("Add New Course");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Fields
        JTextField codeField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField creditField = new JTextField();
        JTextField instNameField = new JTextField();
        JTextField instQualField = new JTextField();

        JButton addBtn = new JButton("Add Course");

        add(new JLabel("Course Code:"));
        add(codeField);

        add(new JLabel("Course Title:"));
        add(titleField);

        add(new JLabel("Credit Hours:"));
        add(creditField);

        add(new JLabel("Instructor Name:"));
        add(instNameField);

        add(new JLabel("Instructor Qualification:"));
        add(instQualField);

        add(addBtn);

        addBtn.addActionListener(e -> {
            try {
                String code = codeField.getText().trim();
                String title = titleField.getText().trim();
                int credits = Integer.parseInt(creditField.getText().trim());
                //this dumb fuck is allowing negative credit hours !!! REMINDER TO MYSELF: NEED TO FIX
                if (credits <= 0 || credits > 6) { //max 6 credit hours allowed per course
                    JOptionPane.showMessageDialog(
                            this,
                            "Credit hours must be between 1 and 6",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                String instName = instNameField.getText().trim();
                String instQual = instQualField.getText().trim();

                if (code.isEmpty() || title.isEmpty() || instName.isEmpty() || instQual.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All fields must be filled!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                CourseInstructor instructor = new CourseInstructor(instName, instQual);
                Course course = new Course(code, title, credits, instructor);

                boolean added = courses.add(course);
                if (!added) {
                    JOptionPane.showMessageDialog(this, "Course code already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }//same as studentGUI. this will go to add method in RecordList. there it will check if same id already exists
                //if yes it will return flase. else it will add new and return true

                src.model.DataStore<Course> courseStore = new src.model.DataStore<>();
                courseStore.saveToFile("courses.dat", courses.getAll());


                JOptionPane.showMessageDialog(this, "Course Added Successfully!");
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Credit hours must be a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setVisible(true);
    }
}
