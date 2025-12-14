package src.view;

import src.model.RecordList;
import src.model.student.*;
import src.model.DataStore;

import javax.swing.*;
import java.awt.*;

public class AddStudentGUI extends JFrame {

    private RecordList<Student> students;
    private DataStore<Student> studentStore = new DataStore<>();

    public AddStudentGUI(RecordList<Student> students) {
        this.students = students;

        setTitle("Add New Student");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // FORM FIELDS
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();

        // RADIO BUTTONS FOR STUDENT TYPE
        JRadioButton sciBtn = new JRadioButton("Science Student");
        JRadioButton engBtn = new JRadioButton("Engineering Student");
        JRadioButton artsBtn = new JRadioButton("Arts Student");

        ButtonGroup group = new ButtonGroup();
        group.add(sciBtn);
        group.add(engBtn);
        group.add(artsBtn);

        sciBtn.setSelected(true); // default selected science button

        JPanel radioPanel = new JPanel(new GridLayout(3, 1));
        radioPanel.add(sciBtn);
        radioPanel.add(engBtn);
        radioPanel.add(artsBtn);

        JButton saveBtn = new JButton("Add Student");

        // LAYOUT
        setLayout(new GridLayout(4, 2, 10, 10));
        add(new JLabel("Student ID:"));
        add(idField);
        add(new JLabel("Name:"));
        add(nameField);
        add(new JLabel("Student Type:"));
        add(radioPanel);
        add(new JLabel(""));
        add(saveBtn);

        // BUTTON ACTION
        saveBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();

            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "All fields are required!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Student newStudent;
            String program;

            if (sciBtn.isSelected()) {
                program = "Science Program";
                newStudent = new ScienceStudent(id, name, program);
            } else if (engBtn.isSelected()) {
                program = "Engineering Program";
                newStudent = new EngineeringStudent(id, name, program);
            } else {
                program = "Arts Program";
                newStudent = new ArtsStudent(id, name, program);
            }

            boolean added = students.add(newStudent);
            //this will go to add method in recordList. it will check if student id already exists.
            //if yes it will return false. else it will add new student and return yes
            if (!added) {
                JOptionPane.showMessageDialog(this, "Student ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Student.resetTotalStudents(students.size());

            studentStore.saveToFile("students.dat", students.getAll());

            JOptionPane.showMessageDialog(this,
                    "Student added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            this.dispose();
        });
    }
}