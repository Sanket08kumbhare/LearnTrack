package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;


public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public Course addCourse(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {
        InputValidator.requireNonBlank(courseName,  "Course name");
        InputValidator.requireNonBlank(description, "Description");
        InputValidator.requirePositive(durationInWeeks, "Duration (weeks)");

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks);
        repository.save(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public List<Course> getActiveCourses() {
        return repository.findAllActive();
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        Course course = repository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course", id);
        }
        return course;
    }

    public void toggleCourseStatus(int id) throws EntityNotFoundException {
        Course course = findCourseById(id);
        if (course.isActive()) {
            course.deactivate();
            System.out.println("  [INFO] Course deactivated.");
        } else {
            course.activate();
            System.out.println("  [INFO] Course activated.");
        }
        repository.update(course);
    }

    public int getTotalCount() {
        return repository.count();
    }
}
