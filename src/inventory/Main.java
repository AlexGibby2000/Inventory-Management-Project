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
            displayProductInfo(product);
        }
        System.out.println("Total inventory value: $"+String.format("%.2f",calculateTotalInvValue(products)));
        displaySearchResult(products, 103);
        displaySearchResult(products, 99);
    }
            public static double calculateTotalInvValue(ArrayList<Product>inventory){
                double total=0.00;
                for (Product product: inventory){
                    total+=product.getTotalValue();
                }
                return total;
        }
        public static Product getProductById(ArrayList<Product> inventory, int id){
            for (Product product: inventory){
                if (id==product.getId()){
                    return product;
                }
            }
            return null;
        }
        public static void displaySearchResult(ArrayList<Product> inventory,int id){
            Product searchResult=getProductById(inventory,id);
            System.out.println("\nSearch for ID "+id+": ");
            if (searchResult!=null){
                displayProductInfo(searchResult);
             }
            else {
                 System.out.println("No product with ID "+id+" found in the inventory");
             }

        }
        public static void displayProductInfo(Product product){
            System.out.println("ID: "+product.getId());
            System.out.println("Name: "+product.getName());
            System.out.println("Price: $"+product.getPrice());
            System.out.println("Quantity: "+product.getQuantity());
            System.out.println("Inventory Value: $"+String.format("%.2f",product.getTotalValue())+"\n");
        }
}
