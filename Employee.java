class Person{
    String name;
    Person(){
        this("Texas");//Within same class
        System.out.println("Default Constructor Called");
    }
    Person(String name){
        System.out.println("Name: "+name);
    }
}

public class Employee extends Person{
    Employee(){
        super();
        System.out.println("Child Default Constructor");
    }
    Employee(String name){
        super(name);
    }
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee("College");
    }
}