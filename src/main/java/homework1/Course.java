package homework1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Course {
    private String courseName;
    private Teacher teacher;
    private List<Student> courseStudents = new ArrayList<>();

    public Course(String courseName, Teacher teacher) {
        this.courseName = courseName;
        this.teacher = teacher;
    }

    public void addStudentToCourse(Student student) {
        if (!courseStudents.contains(student)) {
            courseStudents.add(student);
        }
    }

    public String getCourseName() {
        return courseName;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public List<Student> getCourseStudents() {
        return Collections.unmodifiableList(new ArrayList<>(courseStudents)); //здесь возвращаем немодифаед копию, чтобы через гетер нельзя было поменять поле
    }

    @Override
    public String toString() {
      return "Course{" +
                "courseName='" + courseName + '\'' +
                ", teacher=" + teacher +
                ", studentsCount=" + courseStudents.size() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(courseName, course.courseName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseName);
    }
}
