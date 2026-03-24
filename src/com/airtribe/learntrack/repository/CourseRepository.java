package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;
import java.util.List;

public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public void save(Course course) {
        courses.add(course);
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public Course findById(int id) {
        for (Course c : courses) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public List<Course> findAllActive() {
        List<Course> active = new ArrayList<>();
        for (Course c : courses) {
            if (c.isActive()) {
                active.add(c);
            }
        }
        return active;
    }

    public boolean update(Course updated) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId() == updated.getId()) {
                courses.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public int count() {
        return courses.size();
    }
}
