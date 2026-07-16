import java.util.*;

class Product {

    String name;
    double price;
    int id;  

    Product(String name, double price, int id ) {
        this.name = name;
        this.price = price;
        this.id = id;
    }
}

class Cart {

    Scanner sc = new Scanner(System.in);

    HashMap<Integer, Product> cartStore = new HashMap<>();
    
    void addProduct(Product p) {
        cartStore.put(p.id, p);
    }

    void viewCart() {
        if(!cartStore.isEmpty()){

            System.out.print("\nYour cart has:");
            for(Product p : cartStore.values()) {

                System.out.println("\n" + p.name + " - Rs " + p.price);
            }
        }else {
            System.out.println("\nYour cart is empty");
        }
    }

    void checkout() {
        double total = 0;
        if(!cartStore.isEmpty()){
            System.out.println("\nYou successfuly bought: ");
            for(Product p : cartStore.values()) {
                   
                    System.out.println("** " + p.name + " - Rs " + p.price);
                    
                    total += p.price;
            }
            System.out.println("Total price: " + total);
            cartStore.clear();
        }
        else {
            System.out.println("Your cart is empty");
        }
    }
    void search(int searchItem) {
        switch (searchItem) {
            case 1:
                if(!cartStore.isEmpty()){

                    System.out.print("Enter id: ");
                    int choice = sc.nextInt();

                    boolean flag = false;

                    if(cartStore.containsKey(choice)){
                        Product foundProduct = cartStore.get(choice);
                        System.out.println(foundProduct.id + "\n" + foundProduct.name + " - Rs " + foundProduct.price);
                        flag = true;
                    }

                    if(!flag) {
                        System.out.println("Item not found");
                    }

                }else {
                    System.out.println("\nYour cart is empty");
                }   
                break;
            case 2:
                 if(!cartStore.isEmpty()){

                    System.out.print("Enter name: ");
                    String choice = sc.next();

                    boolean flag = false;

                    for(Product p : cartStore.values()) {
                        if(p.name.equalsIgnoreCase(choice)) {
                            System.out.println("\n" + p.name + " - Rs " + p.price);
                            flag = true;
                        }
                    }

                    if(!flag) {
                        System.out.println("Item not found");
                    }

                }else {
                    System.out.println("\nYour cart is empty");
                }         
                break;
            case 3:
                if(!cartStore.isEmpty()){

                    System.out.print("Enter price: ");
                    double choice = sc.nextDouble();

                    boolean flag = false;

                    for(Product p : cartStore.values()) {
                        if(p.price == choice) {
                            System.out.println("\n" + p.name + " - Rs " + p.price);
                            flag = true;
                        }
                    }
                    
                    if(!flag) {
                        System.out.println("Item not found");
                    }
                    
                }else {
                    System.out.println("\nYour cart is empty");
                }         
                break;
            default:
                System.out.println("Entered choice is wrong try again");
                break;
        }
    }
}



public class Test {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        Cart myCart = new Cart();

        int choice = 1;

        while(choice != 5){

            System.out.println(
                "\n--- Welcome to Rishu's Bazaar ---\n1. Add Item to Cart \n2. View Cart \n3. Checkout & Pay \n4. Search Item\n5. Exit\n");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter id: ");
                    int id = sc.nextInt();
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                      

                    Product p = new Product(name, price, id);
                    myCart.addProduct(p);

                    break;
                case 2:

                    myCart.viewCart();

                    break;
                case 3:
                    
                    myCart.checkout();

                    break;
                case 4:
                    
                    System.out.println(
                    "\n--- What do you want to search ?? ---\n1. Id \n2. Name \n3. Price\n");

                    System.out.print("Enter choice: ");
                    int searchItem = sc.nextInt();

                    myCart.search(searchItem);

                    break;

                case 5:
                    System.out.println("Exiting....");
                    break;

                default:
                    System.out.println("Entered choice is wrong try again");
                    break;
            }
        }
        sc.close();
    }
}