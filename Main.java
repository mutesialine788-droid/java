
class Student {
    String name;
    int age;
}

public class Main {
    public static void main(String[] args) {

        Student student = new Student();

        student.name = "Grace";
        student.age = 23;

        System.out.println("Name: " + student.name);
        System.out.println("Age: " + student.age);
    }
}
