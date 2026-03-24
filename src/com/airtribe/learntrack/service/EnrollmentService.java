package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentService       studentService;
    private final CourseService        courseService;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentService studentService,
                             CourseService courseService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService       = studentService;
        this.courseService        = courseService;
    }

    public Enrollment enroll(int studentId, int courseId)
            throws EntityNotFoundException, InvalidInputException {

        Student student = studentService.findStudentById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException(
                "Student '" + student.getDisplayName() + "' is inactive and cannot be enrolled.");
        }

        Course course = courseService.findCourseById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException(
                "Course '" + course.getCourseName() + "' is inactive and not open for enrollment.");
        }

        if (enrollmentRepository.existsActiveEnrollment(studentId, courseId)) {
            throw new InvalidInputException(
                "Student is already actively enrolled in this course.");
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentId)
            throws EntityNotFoundException {
        studentService.findStudentById(studentId);
        return enrollmentRepository.findByStudentId(studentId);
    }

    public Enrollment findEnrollmentById(int id) throws EntityNotFoundException {
        Enrollment enrollment = enrollmentRepository.findById(id);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment", id);
        }
        return enrollment;
    }


    public void markCompleted(int enrollmentId) throws EntityNotFoundException {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        enrollment.markCompleted();
        enrollmentRepository.update(enrollment);
    }

    public void markCancelled(int enrollmentId) throws EntityNotFoundException {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        enrollment.markCancelled();
        enrollmentRepository.update(enrollment);
    }

    public int getTotalCount() {
        return enrollmentRepository.count();
    }
}
