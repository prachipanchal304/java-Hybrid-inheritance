import java.util.Scanner;
class Product {
    String productName;
    int price;

    void getProduct(Scanner sc) {
        sc.nextLine();
        System.out.print("Enter Product Name: ");
        productName = sc.nextLine();
        System.out.print("Enter Price: ");
        price = sc.nextInt();
    }
}
class Order extends Product {
    int quantity;

    void getOrder(Scanner sc) {
        System.out.print("Enter Quantity: ");
        quantity = sc.nextInt();
    }
}
interface Payment {
    void getPayment();
}
class Customer extends Order implements Payment {
    String name;

    public void getPayment() {
        int total = price * quantity;
        System.out.println("Total Payment: " + total);
    }
    void getCustomer(Scanner sc) {
        sc.nextLine();
        System.out.print("Enter Customer Name: ");
        name = sc.nextLine();
    }
    void display() {
        System.out.println("\nCustomer: " + name);
        System.out.println("Product: " + productName);
        System.out.println("Quantity: " + quantity);
    }
}
public class shoppingSystem{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Customer c = new Customer();

        c.getProduct(sc);
        c.getOrder(sc);
        c.getCustomer(sc);
        c.getPayment();

        c.display();
    }
}