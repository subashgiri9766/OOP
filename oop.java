class Student {
    String name;

    // Constructor
    Student() {
        name = "John";
    }
}

public class oop {
    public static void main(String[] args) {
        Student s = new Student(); // constructor is called here
        System.out.println(s.name);
    }
}