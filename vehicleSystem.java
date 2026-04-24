import java.util.Scanner;
class Vehicle {
    String vehicleName;
    int price;

    void getVehicle(Scanner sc) {
        sc.nextLine();
        System.out.println("Enter Vehicle Name: ");
        vehicleName = sc.nextLine();
        System.out.println("Enter Price: ");
        price = sc.nextInt();
    }
}
class Car extends Vehicle {
    String model;

    void getCar(Scanner sc) {
        sc.nextLine();
        System.out.println("Enter Model: ");
        model = sc.nextLine();
    }
}
interface Insurance {
    void getInsurance(Scanner sc);
}
class Owner extends Car implements Insurance {
    String ownerName;
    int insuranceAmount;

    public void getInsurance(Scanner sc) {
        System.out.println("Enter Insurance Amount: ");
        insuranceAmount = sc.nextInt();
    }
    void getOwner(Scanner sc) {
        sc.nextLine();
        System.out.println("Enter Owner Name: ");
        ownerName = sc.nextLine();
    }
    void display() {
        System.out.println("Owner: " + ownerName);
        System.out.println("Vehicle: " + vehicleName);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Insurance: " + insuranceAmount);
    }
}
public class vehicleSystem{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Owner o = new Owner();

        o.getVehicle(sc);
        o.getCar(sc);
        o.getOwner(sc);
        o.getInsurance(sc);

        System.out.println("\n=== Details ===");
        o.display();
    }
}