package service;

import java.util.List;

import model.Student;
import repository.IStudentRepository;
import strategy.ISortStrategy;

public class StudentService {
    // phụ thuộc vào abstraction
    private final IStudentRepository repository;

    public StudentService(IStudentRepository repository) {
        this.repository = repository;
    }

    public void addStudent(Student student) {
        repository.save(student);
    }

    // tuân thủ OCP: cho phép mở rộng mà không cần sửa đổi
    public List<Student> getAndSortStudents(ISortStrategy sortStrategy) {
        List<Student> students = repository.findAll();
        sortStrategy.sort(students); // không cần biết chi tiết về cách sắp xếp
        return students;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }
}
