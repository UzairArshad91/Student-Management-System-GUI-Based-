package src.view;

import src.model.RecordList;
import src.model.course.Course;
import src.model.student.Student;

import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {

    private RecordList<Student> students;
    private RecordList<Course> courses;

    public MainGUI(RecordList<Student> students, RecordList<Course> courses) {
        this.students = students;
        this.courses = courses;

        setTitle("Student Result Management System");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton showStudentsBtn = new JButton("Show All Students");
        JButton showCoursesBtn  = new JButton("Show All Courses");


        //new
        JButton updateStudentBtn = new JButton("Update Student");

        updateStudentBtn.addActionListener(e ->
                new UpdateStudentGUI(students).setVisible(true)
        );

        JButton updateCourseBtn = new JButton("Update Course");
        updateCourseBtn.addActionListener(e ->
                new UpdateCourseGUI(courses).setVisible(true)
        );



        showStudentsBtn.addActionListener(e -> showStudents());
        showCoursesBtn.addActionListener(e -> showCourses());

        JButton addStudentBtn = new JButton("Add New Student");
        addStudentBtn.addActionListener(e -> new AddStudentGUI(students).setVisible(true));

        JButton deleteStudentBtn = new JButton("Delete Student");
        deleteStudentBtn.addActionListener(e -> {
            String studentID = JOptionPane.showInputDialog(this, "Enter Student ID to delete:");
            if (studentID != null && !studentID.trim().isEmpty()) {
                boolean removed = students.remove(studentID.trim());
                if (removed) {
                    Student.resetTotalStudents(students.size());
                    new src.model.DataStore<Student>().saveToFile("students.dat", students.getAll());
                    JOptionPane.showMessageDialog(this, "Student deleted successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Student not found!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton deleteCourseBtn = new JButton("Delete Course");
        deleteCourseBtn.addActionListener(e -> {
            String courseCode = JOptionPane.showInputDialog(this, "Enter Course Code to delete:");
            if (courseCode != null && !courseCode.trim().isEmpty()) {
                boolean removed = courses.remove(courseCode.trim());
                if (removed) {
                    Course.resetTotalCourses(courses.size());
                    new src.model.DataStore<Course>().saveToFile("courses.dat", courses.getAll());

                    // Remove this course from all student transcripts
                    for (Student s : students.getAll()) {
                        s.getTranscript().getResults().removeIf(r -> r.getCourse().getCourseCode().equalsIgnoreCase(courseCode.trim()));
                    }

                    new src.model.DataStore<Student>().saveToFile("students.dat", students.getAll());
                    JOptionPane.showMessageDialog(this, "Course deleted successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Course not found!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton statsBtn = new JButton("Statistics");
        statsBtn.addActionListener(e -> new StatisticsGUI(students, courses).setVisible(true));

        JButton addCourseBtn = new JButton("Add New Course");
        addCourseBtn.addActionListener(e -> new AddCourseGUI(courses).setVisible(true));

        JButton viewReportBtn = new JButton("View Report by Student");
        viewReportBtn.addActionListener(e -> new ViewStudentReportGUI(students).setVisible(true));

        JButton removeTranscriptBtn = new JButton("Remove Transcript Entry");
        removeTranscriptBtn.addActionListener(e ->
                new RemoveTranscriptGUI(students, courses).setVisible(true)
        );

        JButton viewCourseReportBtn = new JButton("View Report by Course");
        viewCourseReportBtn.addActionListener(e -> new ViewCourseReportGUI(students, courses).setVisible(true));

        JButton addTranscriptBtn = new JButton("Add/Update Transcript");
        addTranscriptBtn.addActionListener(e -> {
            if (students.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No students available. Add a student first!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (courses.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No courses available. Add a course first!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            new AddTranscriptGUI(students, courses).setVisible(true);
        });


        JPanel studentPanel = new JPanel(new GridLayout(5, 1, 5, 5));
        studentPanel.setBorder(BorderFactory.createTitledBorder("Student Management"));
        studentPanel.add(addStudentBtn);
        studentPanel.add(deleteStudentBtn);
        studentPanel.add(showStudentsBtn);
        studentPanel.add(viewReportBtn);
        studentPanel.add(updateStudentBtn); //new


        JPanel coursePanel = new JPanel(new GridLayout(5, 1, 5, 5));
        coursePanel.setBorder(BorderFactory.createTitledBorder("Course Management"));
        coursePanel.add(addCourseBtn);
        coursePanel.add(deleteCourseBtn);
        coursePanel.add(showCoursesBtn);
        coursePanel.add(viewCourseReportBtn);
        coursePanel.add(updateCourseBtn);




        JPanel transcriptPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        transcriptPanel.setBorder(BorderFactory.createTitledBorder("Transcript & Statistics"));
        transcriptPanel.add(addTranscriptBtn);
        transcriptPanel.add(removeTranscriptBtn);
        transcriptPanel.add(statsBtn);

        JPanel mainPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50)); // optional padding
        mainPanel.add(studentPanel);
        mainPanel.add(coursePanel);
        mainPanel.add(transcriptPanel);

        add(mainPanel);

    }

    private void showStudents() {
        JTextArea text = new JTextArea();
        text.setEditable(false);

        text.setFont(new Font("Courier New", Font.BOLD, 16));

        for (Student s : students.getAll()) {
            text.append(s.displayResults());
            text.append("\n\n");
        }

        showScrollWindow("All Students", text);
    }


    private void showCourses() {
        JTextArea text = new JTextArea();
        text.setEditable(false);

        text.setFont(new Font("Courier New", Font.BOLD, 14));

        text.append(String.format(
                "%-10s %-34s %5s | %s%n",
                "Code", "Title", "CH", "Instructor (Qualification)"
        ));
        text.append("-----------------------------------------------------------------------------------\n");


        for (Course c : courses.getAll()) {
            text.append(c.toString() + "\n");
        }

        showScrollWindow("All Courses", text);
    }


    private void showScrollWindow(String title, JTextArea text) {
        JFrame frame = new JFrame(title);
        frame.setSize(756, 550);

        JScrollPane scrollPane = new JScrollPane(text);

        text.setCaretPosition(0);

        frame.add(scrollPane);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

}
