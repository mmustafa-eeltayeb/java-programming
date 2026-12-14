class StudentQ47 {
    private String name;
    private int age;

    public StudentQ47(String name, int age) {
        this.name = name;
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be negative.");
        }
    }
}

public class Q47_StudentEncapsulation {
    public static void main(String[] args) {
        StudentQ47 student = new StudentQ47("Mustafa", 21);

        student.setAge(22);
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());

        student.setAge(-3);
        System.out.println("Age after invalid update: " + student.getAge());
    }
}
