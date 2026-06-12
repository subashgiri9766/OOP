class Student1 {
    int id;
    String name;
}

class TestStudent {
    public static void main(String[] args) {
        Student1 s1 = new Student1();
        s1.id = 100;
        s1.name = "Subash";
        System.out.println(s1.id);
        System.out.println(s1.name);
    }
}
