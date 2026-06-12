class Student {
    String name;
    int id;
    Student(String name, int id){
        this.name=name;
     this.id=id;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Id: "+id);
    }
}
public class ArrayObject {
    public static void main(String[] args) {
        Student[] students = new Student[3];
        students[0] = new Student("Subash", 13);
        students[1] = new Student("Bashista", 14);
        students[2] = new Student("Shirish", 15);
        students[0].display();
        for(int i=0; i<students.length; i++){
            students[i].display();
            System.out.println();
        }
    }
    
}