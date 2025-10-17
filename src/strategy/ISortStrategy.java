package strategy;

import java.util.List;
import model.Student;

public interface ISortStrategy {
    void sort(List<Student> students);
}