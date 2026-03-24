package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student addStudent(String firstName, String lastName, String batch)
            throws InvalidInputException {
        validateNameAndBatch(firstName, lastName, batch);

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, batch);
        repository.save(student);
        return student;
    }

    public Student addStudent(String firstName, String lastName,
                              String email, String batch)
            throws InvalidInputException {
        validateNameAndBatch(firstName, lastName, batch);
        InputValidator.requireValidEmail(email);

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        repository.save(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public List<Student> getActiveStudents() {
        return repository.findAllActive();
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        Student student = repository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student", id);
        }
        return student;
    }

    public void updateStudent(int id, String firstName, String lastName,
                              String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);  
        validateNameAndBatch(firstName, lastName, batch);
        if (email != null && !email.isBlank()) {
            InputValidator.requireValidEmail(email);
            student.setEmail(email);
        }
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setBatch(batch);
        repository.update(student);
    }

    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        if (!student.isActive()) {
            System.out.println("  [INFO] Student is already inactive.");
            return;
        }
        student.setActive(false);
        repository.update(student);
    }

    private void validateNameAndBatch(String firstName, String lastName, String batch)
            throws InvalidInputException {
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName,  "Last name");
        InputValidator.requireNonBlank(batch,     "Batch");
    }

    public int getTotalCount() {
        return repository.count();
    }
}
