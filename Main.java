import java.util.*;

abstract class Student {
    protected String name, program, studentID;
    private Transcript trans;
    static int totalStudents;

    public Student(String name, String program, String studentID) {
        this.name = name;
        this.program = program;
        this.studentID = studentID;
        this.trans = new Transcript();
        totalStudents++;
    }

    public String getName() {
        return name;
    }
    public String getProgram() {
        return program;
    }
    public String getStudentID() {
        return studentID;
    }
    public static int totalStudents() {
        return totalStudents;
    }
    public Transcript getTranscript() {
        return trans;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setProgram(String program) {
        this.program = program;
    }
    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    abstract void addCourse();
    abstract void calculateGPA();
    abstract String displayResults();
}

class ScienceStudent extends Student implements ResultCalculator{
    public ScienceStudent(String name, String program, String studentID) {
        super(name, program, studentID);
    }

    void addCourse() {

    }

    void calculateGPA() {

    }

    String displayResults() {
        return "Science Student Results";
    }

    public void calculateTotal() {

    }

    public void calculatePercentage() {

    }

    public void calculateGrade() {

    }
}

class ArtsStudent extends Student implements ResultCalculator{
    public ArtsStudent(String name, String program, String studentID) {
        super(name, program, studentID);
    }

    void addCourse() {

    }

    void calculateGPA() {

    }

    String displayResults() {
        return "Arts Student Results";
    }

    public void calculateTotal() {

    }

    public void calculatePercentage() {

    }

    public void calculateGrade() {

    }
}

class EngineeringStudent extends Student implements ResultCalculator{
    public EngineeringStudent(String name, String program, String studentID) {
        super(name, program, studentID);
    }

    void addCourse() {

    }

    void calculateGPA() {

    }

    String displayResults() {
        return "Science Student Results";
    }

    public void calculateTotal() {

    }

    public void calculatePercentage() {

    }

    public void calculateGrade() {

    }
}

class Transcript{
    private List<ResultEntry> results;
    public void addResultEntry(ResultEntry r){
        results.add(r);
    }

    public void getGPA(){

    }
    public void getTotalMarks(){

    }
}

class ResultEntry{
    private Course course;
    private double marksObtained;
    public ResultEntry(Course course, double marksObtained) {
        this.course = course;
        this.marksObtained = marksObtained;
    }
    public Course getCourse() {
        return course;
    }
    public double getMarksObtained() {
        return marksObtained;
    }
    public void setCourse(Course course) {
        this.course = course;
    }
    public void setMarksObtained(double marksObtained) {
        this.marksObtained = marksObtained;
    }
}

class Course{
    private String courseCode, title;
    private int creditHours;
    CourseInstructor courseInstructor;
    static int totalCourses;
    public Course(String courseCode, String title, int creditHours) {
        this.courseCode = courseCode;
        this.title = title;
        this.creditHours = creditHours;
        totalCourses++;
    }
    public String getCourseCode() {
        return courseCode;
    }
    public String getTitle() {
        return title;
    }
    public int getCreditHours() {
        return creditHours;
    }
    public CourseInstructor getCourseInstructor() {
        return courseInstructor;
    }
    public static int totalCourses() {
        return totalCourses;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setCreditHours(int creditHours) {
        this.creditHours = creditHours;
    }
    public void setCourseInstructor(CourseInstructor courseInstructor) {
        this.courseInstructor = courseInstructor;
    }

    public String displayCourseDetails(){
        return "Course Code: " + courseCode + "\n" + "Title: " + title + "\n" + "Credit Hours: " + creditHours+ "\n" + "Course Instructor: " + courseInstructor.getName();
    }
}

class CourseInstructor{
    private String name, qualification;
    public CourseInstructor(String name, String qualification) {
        this.name = name;
        this.qualification = qualification;
    }
    public String getName() {
        return name;
    }
    public String getQualification() {
        return qualification;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setQualification(String qualification) {
        this.qualification = qualification;
    }
}

class RecordList<T>{
    List<T> items;
    public RecordList() {
        items = new ArrayList<>();
    }
    public void add(T item){
        items.add(item);
    }
    public void remove(String id){
    }
    public void getAll(){

    }
}

class DataStore<T>{
    public void saveToFile(String fileName, List<T> items){

    }
    public void loadFromFile(String fileName){

    }
}

interface ResultCalculator{
    static final double passMarks=50.0;
    public void calculateTotal();
    public void calculatePercentage();
    public void calculateGrade();

}

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static RecordList<Student> students = new RecordList<>();
    static RecordList<Course> courses = new RecordList<>();

    static DataStore<Student> studentDataStore = new DataStore<>();
    static DataStore<Course> courseDataStore = new DataStore<>();
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }

}