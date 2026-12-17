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

        System.out.println("===== INVENTORY =====\n");
        for (Product product : products){
            System.out.println("ID: "+product.getId());
            System.out.println("Name: "+product.getName());
            System.out.println("Price: $"+product.getPrice());
            System.out.println("Quantity: "+product.getQuantity());
            System.out.println("Inventory Value: $"+String.format("%.2f",product.getTotalValue())+"\n");
        }
        System.out.println("Total inventory value: $"+totalInvValue(products));
    }
            public static double totalInvValue(ArrayList<Product>inv){
                double total=0.00;
                for (Product product: inv){
                    total+=product.getTotalValue();
                }
                return total;
        }
}
