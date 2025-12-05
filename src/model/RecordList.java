// src/RecordList.java
package src.model;  // or leave empty if you don't want a package

import java.util.ArrayList;
import java.util.List;

import src.model.course.Course;
import src.model.student.Student;

public class RecordList<T> {
    private List<T> items;

    public RecordList() {
        this.items = new ArrayList<>();
    }

    public void add(T item) {
        items.add(item);
    }

    public boolean remove(String id) {
        return items.removeIf(item -> {
            if (item instanceof Student s) {
                return s.getStudentID().equals(id);
            }
            if (item instanceof Course c) {
                return c.getCourseCode().equals(id);
            }
            return false;
        });
    }

    public List<T> getAll() {
        return new ArrayList<>(items); // defensive copy
    }

    public T findById(String id) {
        for (T item : items) {
            if (item instanceof Student s && s.getStudentID().equals(id)) {
                return item;
            }
            if (item instanceof Course c && c.getCourseCode().equals(id)) {
                return item;
            }
        }
        return null;
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}