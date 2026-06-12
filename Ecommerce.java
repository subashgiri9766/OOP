 class Product{
    private int productId;
    private String productName;
    private double price;


    Product(int productId, String productName, double price){
        this.productId =productId;
        this.productName=productName;
        this.price=price;

    }
    public void display(){
        System.out.println("Product Id: "+productId);
        System.out.println("Product Name "+productName);
        System.out.println("Product Price "+price);
    }
}

public class Ecommerce {
    public static void main(String[] args) {
        Product product1 = new Product(1, "Mobile", 120000);
        Product product2 = new Product(2, "Laptop", 500000);

        product1.display();
        product2.display();
    }
 }
