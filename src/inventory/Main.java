package inventory;

import java.util.ArrayList;
public class Main {
     public static void main(String[] args) {
        Product milk = new Product(101,"Milk",4.99,25);
        Product bread = new Product(102,"Bread",3.49,10);
        Product eggs = new Product(103,"Eggs",5.99,15);

        ArrayList<Product> products = new ArrayList<>();
        products.add(milk);
        products.add(bread);
        products.add(eggs);

        for(Product product : products){
            System.out.println("Name: "+product.getName()+" Price: $"+product.getPrice());
        }
    }
}
