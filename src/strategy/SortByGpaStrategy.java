package strategy;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import model.Student;

public class SortByGpaStrategy implements ISortStrategy {
    @Override
    public void sort(List<Student> students) {
        Collections.sort(students, Comparator.comparing(Student::getGpa).reversed());
    }
}
