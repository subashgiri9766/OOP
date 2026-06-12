class Student2 {
   int id;
   String name;
   
   void insertRecord(int id, String name){
    this.id = id;
    this.name = name;
   }
   void display(){
    System.out.println("Id: "+id);
    System.out.println("Name: "+name);
   }
}

public class TestStudent2 {
   public static void main(String[] args) {
      Student2 s1 = new Student2();
      s1.insertRecord(12, "Subash");
      s1.display();
   }
}

