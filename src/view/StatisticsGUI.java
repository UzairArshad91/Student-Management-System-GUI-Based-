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
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        int passedCount = 0;
        for (Student s : students.getAll()) {
            if (s.hasPassed()) {
                passedCount++;
            }
        }//passed student

        int failedCount = 0;

        for (Student s : students.getAll()) {
            if (!s.hasPassed()) {
                failedCount++;
            }
        }//failed stu

        int scienceCount = 0;
        int artsCount = 0;
        int engCount = 0;


        for (Student s : students.getAll()) {
            System.out.println("to chek what get prog is returning : "+s.getProgram()); //remove later
            switch (s.getProgram()) {
                case "Science Program" -> scienceCount++;
                case "Arts Program" -> artsCount++;
                case "Engineering Program" -> engCount++;
            }
        }//each prog stu



        JLabel totalStudentsLbl = new JLabel("Total Students: " + Student.getTotalStudents());
        JLabel totalCoursesLbl = new JLabel("Total Courses: " + Course.getTotalCourses());
        JLabel passMarksLbl = new JLabel("Pass Marks: " + ResultCalculator.passMarks);
        JLabel passedLabel = new JLabel("Passed Students: " + passedCount);
        JLabel scienceLbl = new JLabel("Science Students: " + scienceCount);
        JLabel artsLbl = new JLabel("Arts Students: " + artsCount);
        JLabel engLbl = new JLabel("Engineering Students: " + engCount);



        JLabel failedLabel = new JLabel("Failed Students: " + failedCount);

        passedLabel.setForeground(new Color(0, 100, 0));
        failedLabel.setForeground(new Color(100,0,0));

        totalStudentsLbl.setHorizontalAlignment(SwingConstants.CENTER);
        totalCoursesLbl.setHorizontalAlignment(SwingConstants.CENTER);
        failedLabel.setHorizontalAlignment(SwingConstants.CENTER);
        passMarksLbl.setHorizontalAlignment(SwingConstants.CENTER);
        passedLabel.setHorizontalAlignment(SwingConstants.CENTER);


        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS)); // vertical stacking

        totalStudentsLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsPanel.add(totalStudentsLbl);
        statsPanel.add(Box.createVerticalStrut(50));

        totalCoursesLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsPanel.add(totalCoursesLbl);
        statsPanel.add(Box.createVerticalStrut(50));

        passMarksLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsPanel.add(passMarksLbl);
        statsPanel.add(Box.createVerticalStrut(50));


        passedLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsPanel.add(passedLabel);
        statsPanel.add(Box.createVerticalStrut(50));

        failedLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsPanel.add(failedLabel);
        statsPanel.add(Box.createVerticalStrut(50));

        scienceLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsPanel.add(scienceLbl);
        statsPanel.add(Box.createVerticalStrut(50));

        artsLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsPanel.add(artsLbl);
        statsPanel.add(Box.createVerticalStrut(50));

        engLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsPanel.add(engLbl);
        statsPanel.add(Box.createVerticalStrut(50));


        for (Course c : courses.getAll()) {//will select each course at a time
            double totalMarks = 0;
            int count = 0;
            for (Student s : students.getAll()) {//each student for said course
                for (var r : s.getTranscript().getResults()) {
                    if (r.getCourse().getCourseCode().equalsIgnoreCase(c.getCourseCode())) {
                        totalMarks += r.getMarksObtained();
                        count++;
                    }
                }
            }//count all student marks for one course onlt
            double avgMarks = (count == 0) ? 0 : totalMarks / count;
            JLabel courseAvgLabel = new JLabel(c.getCourseCode() + " Avg Marks: " + String.format("%.2f", avgMarks));
            courseAvgLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            statsPanel.add(courseAvgLabel);
            statsPanel.add(Box.createVerticalStrut(50));//telling avg for 1 course
        }//each course avg

        JScrollPane scrollPane = new JScrollPane(statsPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        add(scrollPane, BorderLayout.CENTER);


        setVisible(true);
    }
}
