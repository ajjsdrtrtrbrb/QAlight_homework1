package homework1;

public class Teacher extends Person{
    private String specialty;
    public Teacher(String name, int age, Gender gender,String specialty){
        super(name,age,gender);
        this.specialty=specialty;
    }
    public String getSpecialty(){
        return specialty;
    }
    public void introduce(){
        System.out.println("i am teacher "+getName()+
                " my gender "+getGender()+" my age "+getAge()+" my speciality "+specialty);
    }

    @Override
    public String toString() {
        return "Teacher "+getName()+" {" +
                "specialty='" + specialty + '\'' +
                '}';
    }
}
