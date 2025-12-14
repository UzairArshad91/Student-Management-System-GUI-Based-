package src.view;

import src.model.RecordList;
import src.model.course.Course;
import src.model.course.CourseInstructor;

import javax.swing.*;
import java.awt.*;

public class UpdateCourseGUI extends JFrame {

    public UpdateCourseGUI(RecordList<Course> courses) {

        setTitle("Update Course");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 2, 10, 10));

        JTextField codeField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField creditField = new JTextField();
        JTextField instNameField = new JTextField();
        JTextField instQualField = new JTextField();

        JButton checkBtn = new JButton("Check Course");
        JButton updateBtn = new JButton("Update Course");

        // Disable update fields initially
        titleField.setEnabled(false);
        creditField.setEnabled(false);
        instNameField.setEnabled(false);
        instQualField.setEnabled(false);
        updateBtn.setEnabled(false);

        add(new JLabel("Course Code:"));
        add(codeField);

        add(checkBtn);
        add(new JLabel());

        add(new JLabel("New Title:"));
        add(titleField);

        add(new JLabel("New Credit Hours:"));
        add(creditField);

        add(new JLabel("Instructor Name:"));
        add(instNameField);

        add(new JLabel("Instructor Qualification:"));
        add(instQualField);

        add(updateBtn);

        // STEP 1: CHECK COURSE
        checkBtn.addActionListener(e -> {
            String code = codeField.getText().trim();
            Course c = courses.findById(code);

            if (c == null) {
                JOptionPane.showMessageDialog(this,
                        "Course not found!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            titleField.setText(c.getTitle());
            creditField.setText(String.valueOf(c.getCreditHours()));
            instNameField.setText(c.getCourseInstructor().getName());
            instQualField.setText(c.getCourseInstructor().getQualification());

            titleField.setEnabled(true);
            creditField.setEnabled(true);
            instNameField.setEnabled(true);
            instQualField.setEnabled(true);
            updateBtn.setEnabled(true);

            JOptionPane.showMessageDialog(this,
                    "Course found. You may update.");
        });

        // STEP 2: UPDATE COURSE
        updateBtn.addActionListener(e -> {
            try {
                String code = codeField.getText().trim();
                Course c = courses.findById(code);
                if (c == null) return;

                String newTitle = titleField.getText().trim();
                int newCredits = Integer.parseInt(creditField.getText().trim());//text fiels
                //this dumb fuck is allowing negative credit hours !!! REMINDER TO MYSELF: NEED TO FIX

                if (newCredits <= 0 || newCredits > 6) { //max 6 allowed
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

                if (newTitle.isEmpty() || instName.isEmpty() || instQual.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "All fields must be filled!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                c.setTitle(newTitle);
                c.setCreditHours(newCredits);
                c.setCourseInstructor(new CourseInstructor(instName, instQual));

                new src.model.DataStore<Course>()
                        .saveToFile("courses.dat", courses.getAll());

                JOptionPane.showMessageDialog(this,
                        "Course updated successfully!");

                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Credit hours must be a number!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        setVisible(true);
    }
}
