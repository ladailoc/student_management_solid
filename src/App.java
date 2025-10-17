import java.util.List;

import model.Student;
import repository.IStudentRepository;
import repository.InMemoryStudentRepository;
import service.StudentService;
import strategy.ISortStrategy;
import strategy.SortByGpaStrategy;
import strategy.SortByNameStrategy;

public class App {
    public static void main(String[] args) {
        IStudentRepository repository = new InMemoryStudentRepository();
        ISortStrategy sortByName = new SortByNameStrategy();
        ISortStrategy sortByGpa = new SortByGpaStrategy();

        StudentService studentService = new StudentService(repository);

        studentService.addStudent(new Student(1, "Nguyen Van A", 3.6));
        studentService.addStudent(new Student(2, "Tran Thi B", 3.2));
        studentService.addStudent(new Student(3, "Le Van C", 3.9));

        System.out.println("--- Danh sách sinh viên ban đầu ---");
        studentService.getAllStudents().forEach(System.out::println);

        System.out.println("\n--- Sắp xếp theo tên ---");
        List<Student> sortedByName = studentService.getAndSortStudents(sortByName);
        sortedByName.forEach(System.out::println);

        System.out.println("\n--- Sắp xếp theo GPA ---");
        List<Student> sortedByGpa = studentService.getAndSortStudents(sortByGpa);
        sortedByGpa.forEach(System.out::println);

    }

}
