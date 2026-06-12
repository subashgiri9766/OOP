class Model {
    int modelNumber;
    String modelName;
    Model(){

    }

    Model(int num, String name){
        System.out.println("Mode Number: "+" "+"Name: "+name);
    }
    void insertRecord(int num, String name){
        this.modelNumber = num;
        this.modelName = name;
    }
    void display(){
        System.out.println("Car Model Number: "+modelNumber);
        System.out.println("Car Model Name: "+modelName);
    }
}
public class Car{
    public static void main(String[] args){
        Model ml = new Model();
        ml.modelNumber = 10137;
        ml.modelName = "BMW";
        ml.display();

        Model m2 = new Model();
        m2.insertRecord(2468, "Bugati");
        m2.display();
    }
}