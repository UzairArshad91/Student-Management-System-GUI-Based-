package src.view;

import src.model.RecordList;
import src.model.student.Student;

import javax.swing.*;
import java.awt.*;

public class UpdateStudentGUI extends JFrame {

    public UpdateStudentGUI(RecordList<Student> students) {

        setTitle("Update Student");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();

        String[] programs = {
                "Science Student",
                "Arts Student",
                "Engineering Student"
        };
        JComboBox<String> programBox = new JComboBox<>(programs);//dropdown menu

        JButton checkBtn = new JButton("Check Student");
        JButton updateBtn = new JButton("Update");

        nameField.setEnabled(false);
        programBox.setEnabled(false);
        updateBtn.setEnabled(false);

        add(new JLabel("Student ID:"));
        add(idField);

        add(checkBtn);
        add(new JLabel());

        add(new JLabel("New Name:"));
        add(nameField);

        add(new JLabel("New Program:"));
        add(programBox);

        add(updateBtn);

        checkBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            Student s = students.findById(id);

            if (s == null) {
                JOptionPane.showMessageDialog(this,
                        "Student not found!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            nameField.setText(s.getName());
            programBox.setSelectedItem(s.getProgram());

            nameField.setEnabled(true);
            programBox.setEnabled(true);
            updateBtn.setEnabled(true);

            JOptionPane.showMessageDialog(this, "Student found. You may update.");
        });

        updateBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            Student s = students.findById(id);

            if (s == null) return;

            String newName = nameField.getText().trim();
            String newProgram = (String) programBox.getSelectedItem();

            if (newName.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Name cannot be empty!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            s.setName(newName);
            s.setProgram(newProgram);

            new src.model.DataStore<Student>()
                    .saveToFile("students.dat", students.getAll());

            JOptionPane.showMessageDialog(this,
                    "Student updated successfully!");

            dispose();
        });

        setVisible(true);
    }
}
