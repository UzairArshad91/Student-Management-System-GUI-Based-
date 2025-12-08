// src/course/CourseInstructor.java
package src.model.course;
import java.io.Serializable;

public class CourseInstructor implements Serializable {
    private final String name;
    private final String qualification;

    public CourseInstructor(String name, String qualification) {
        this.name = name;
        this.qualification = qualification;
    }

    public String getName() { return name; }
    public String getQualification() { return qualification; }

    @Override
    public String toString() {
        return name + " (" + qualification + ")";
    }
}