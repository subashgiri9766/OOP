class Student{
    String name;
    int id;
    char sec;
    Student (char sec, int id, String name){
       this.name = name;
       this.id = id;
       this.sec = sec; 
    }
    public void display(){
        System.out.println("Student sec:"+sec);
        System.out.println("Student id:"+id );
        System.out.println("Student name:"+name);
    }

}
public class StudentManagement {
 public static void main(String[] args) {
        Student student1 = new Student('A', 13, "Subash Giri");
        Student student2 = new Student('B', 17, "Bashista Rana Magar");

        student1.display();
        student2.display();
        
    }
}
