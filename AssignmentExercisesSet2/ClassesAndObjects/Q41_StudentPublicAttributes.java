class StudentQ41 {
    public String name;
    public int age;
}

public class Q41_StudentPublicAttributes {
    public static void main(String[] args) {
        StudentQ41 student = new StudentQ41();
        student.name = "Mustafa";
        student.age = 21;

        System.out.println("Name: " + student.name);
        System.out.println("Age: " + student.age);
    }
}
