package homework1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ItSchool implements Filterable{
    private String schoolName;
    private List<Course>courses=new ArrayList<>();
    private List<Student>students=new ArrayList<>();
    public ItSchool(String schoolName){
        this.schoolName=schoolName;
    }
    public void addCourse(String courseName, Teacher teacher){
        //добавляем курс для школы
        courses.add(new Course(courseName,teacher));
    }
    public void addStudentToCourse(Student student,String courseName){
        if(!students.contains(student)) {
            students.add(student); //добавили студента в общий список студентов, если его там нет
        }
        // Ищем курс по имени и добавляем туда студента
        courses.stream().filter(e->e.getCourseName().equalsIgnoreCase(courseName))//берем тот курс, который нужен
                .findFirst()//находим первый попавшийся елемент, возврщает Optional, если не найдет, будет налл
                .ifPresent(c->c.addStudentToCourse(student));//если нашли, добавляем студента
    }

    @Override
    public List<Student> filterByGender(List<Student> students, Gender gender) {
        //фильтруем студенов по гендеру и возвращаем соответсвующий лист
        return students.stream().filter(e->e.getGender()==gender).collect(Collectors.toList());
    }
//разделяем студентов по успеваемости
    @Override
    public Map<String, List<Student>> splitStudentsByAvgGrade(List<Student> students, double grade) {
        return students.stream().collect(Collectors.groupingBy(s->s.getAverageGrade()>grade?"high" : "low"));
    }

    public void printCourses(){
        System.out.println("в школе "+schoolName+" курсы:");
        courses.stream().forEach(System.out::println);
    }
}
