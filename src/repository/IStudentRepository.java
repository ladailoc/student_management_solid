package repository;

import java.util.List;

import model.Student;

public interface IStudentRepository {
    void save(Student student);
    List<Student> findAll();
}