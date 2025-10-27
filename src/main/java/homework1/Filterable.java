package homework1;

import java.util.List;
import java.util.Map;

public interface Filterable {
    public List<Student> filterByGender(List<Student> students, Gender gender);
    public Map<String,List<Student>>splitStudentsByAvgGrade(List<Student>students,double grade);
}
