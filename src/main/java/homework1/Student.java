package homework1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student extends Person{
    private List<CourseCanAttend> studentCourses=new ArrayList<>();
    public Student(String name, int age, Gender gender){
        super(name,age,gender);

    }

    //запись студента на курс
    public void addCourse(Course course){
        studentCourses.add(new CourseCanAttend(course));
    }
    //средняя оценка по всем курсам
    public double getAverageGrade(){
        return studentCourses.stream().map(CourseCanAttend::getGrade)//оценка по каждому курсу
                .filter(Objects::nonNull)//прверка что не нал, чтоюы небыло налпоинтерексепшон
                .mapToDouble(Double::doubleValue)//переводим в примитив дабл
                .average()//возрат срелнюю
                .orElse(0.0);//или 0
    }
    //проверка может ли студент посещать курс
    public boolean canAttendCourse(Course course) {
        return studentCourses.stream()
                .filter(e -> e.getCourse().equals(course))
                .anyMatch(CourseCanAttend::canAttend);
    }

    //все курсы студента
    public List<CourseCanAttend> getStudentCourses(){
        return studentCourses;
    }


    public void introduce(){
        System.out.println("i am student "+getName()+" my gender is "+getGender()
        +" my age is "+getAge()+" my averageGrade "+getAverageGrade());
    }


    // внутренний класс, устанавливает курс, среднюю оченку и флаг оплачен ли кус
    //в зависимости от этого студент может  иметь среднюю оценку, то есть если курс неоплачен,
    //то нельзя установить оченку
    public class CourseCanAttend{
        private Course course;
        private Double grade;
        private boolean isPaid;
        public CourseCanAttend(Course course){
            this.course=course;
            this.isPaid=false;
            this.grade=null;
        }

        public Course getCourse() {
            return course;
        }

        public Double getGrade() {
            return grade;
        }

        public boolean isPaid() {
            return isPaid;
        }


        public void setGrade(Double grade) throws NotPaidCourseException {
            if(!isPaid){
                throw new NotPaidCourseException("course is not paid");
            }
            this.grade = grade;
        }

        public void setPaid(boolean paid) {
            isPaid = paid;
        }
        public boolean canAttend(){
            return isPaid;
        }
    }
}
