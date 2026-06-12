class Student {
    int id;
    String name;

    Student(int id, String name){
        System.out.println("ID: "+id+ " " + "Name: "+name);

    }
}

public class ObjectConstructor {
    public static void main(String[] args) {
        Student s1 = new Student(12,"Subash");
    }
}