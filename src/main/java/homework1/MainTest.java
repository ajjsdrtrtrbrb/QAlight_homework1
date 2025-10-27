package homework1;

import java.util.List;
import java.util.Map;

public class MainTest {
    public static void main(String[] args) throws NotPaidCourseException {
        // 1. Создаём учителей
        Teacher teacher1 = new Teacher("Kolia", 25, Gender.MALE, "QA Manual");
        Teacher teacher2 = new Teacher("Taras", 25, Gender.MALE, "QA Automation");

        // 2. Создаём школу
        ItSchool school = new ItSchool("QALight");

        //  3. Добавляем курсы в школу
        school.addCourse("QA Basic Module", teacher1);
        school.addCourse("QA Automation Module", teacher2);

        // 4. Создаём студентов
        Student st1 = new Student("Alex", 22, Gender.MALE);
        Student st2 = new Student("Ira", 25, Gender.FEMALE);
        Student st3 = new Student("Misha", 28, Gender.MALE);
        Student st4 = new Student("Anna", 28, Gender.FEMALE);

        // 5. Записываем студентов на курсы через объект школы
        school.addStudentToCourse(st1, "QA Basic Module");
        school.addStudentToCourse(st2, "QA Automation Module");
        school.addStudentToCourse(st3, "QA Basic Module");
        school.addStudentToCourse(st3, "QA Automation Module");
        school.addStudentToCourse(st4, "QA Automation Module");

        //  Проверяем, что всё добавилось
        school.printCourses();
        System.out.println("--------------------");

        // 6. Создаём экземпляры курсов (чтобы связать студентов с курсами)
        Course qaBasicModuleCourse = new Course("QA Basic Module", teacher1);
        Course qaAutomationCourse = new Course("QA Automation Module", teacher2);

        // 7. Добавляем каждому студенту курсы, которые он посещает
        st1.addCourse(qaBasicModuleCourse);
        st2.addCourse(qaAutomationCourse);
        st3.addCourse(qaBasicModuleCourse);
        st3.addCourse(qaAutomationCourse);
        st4.addCourse(qaBasicModuleCourse);

        // 💳 8. Оплачиваем курс QA Automation Module для st3
        for (Student.CourseCanAttend c : st3.getStudentCourses()) {
            if (c.getCourse().getCourseName().equals("QA Automation Module")) {
                c.setPaid(true);
            }
        }

        //Пробуем выставить оценки студенту st3
        try {
            for (Student.CourseCanAttend c : st3.getStudentCourses()) {
                if (c.getCourse().getCourseName().equals("QA Automation Module")) {
                    // Этот курс оплачен, можно ставить оценку
                    c.setGrade(4.5);
                } else {
                    // Этот курс не оплачен — будет выброшено исключение
                    c.setGrade(3.0);
                }
            }
        } catch (NotPaidCourseException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println("---------------");

        // 10. Проверяем, может ли студент st3 посещать курс QA Automation
        System.out.println("Студент " + st3.getName() +
                (st3.canAttendCourse(qaAutomationCourse) ? " может " : " не может ") +
                "посещать QA Automation");
        System.out.println("-------------------");

        // 11. Выводим студентов и их средние оценки
        st1.introduce();
        st2.introduce();
        st3.introduce();
        st4.introduce();

        // 12. Учителя
        teacher1.introduce();
        teacher2.introduce();

        //  13. Фильтруем студентов по полу
        System.out.println("\nСтуденты мужского пола:");
        school.filterByGender(List.of(st1, st2, st3,st4), Gender.MALE)
                .forEach(s -> System.out.println(s.getName()));
        System.out.println("-------------------");
        // 14. Оплачиваем и ставим оценки всем студентам для всех курсов
        for (Student st : List.of(st1, st2, st3, st4)) {
            for (Student.CourseCanAttend c : st.getStudentCourses()) {
                c.setPaid(true);
                if (st.getName().equals("Alex")) c.setGrade(4.0);
                else if (st.getName().equals("Ira")) c.setGrade(5.0);
                else if (st.getName().equals("Misha")) c.setGrade(3.5);
                else if (st.getName().equals("Anna")) c.setGrade(2.5);
            }
        }
        // 15. делим студентов по оценкам
        Map<String,List<Student>>groups=school.splitStudentsByAvgGrade(List.of(st1, st2, st3, st4), 3.5);
        System.out.println("\nСтуденты с высокой успеваемостью:");
        groups.get("high").forEach(s -> System.out.println(s.getName() + " - " + s.getAverageGrade()));

        System.out.println("\nСтуденты с низкой успеваемостью:");
        groups.get("low").forEach(s -> System.out.println(s.getName() + " - " + s.getAverageGrade()));
    }
}
