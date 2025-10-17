package repository;

import java.util.ArrayList;
import java.util.List;

import model.Student;

public class InMemoryStudentRepository implements IStudentRepository {
    private final List<Student> studentList = new ArrayList<>();

    @Override
    public void save(Student student) {
        studentList.add(student);
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(studentList);
    }
}