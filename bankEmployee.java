import java.util.Scanner;
class Person {
    String name;
    int age;

    void getPersonData(Scanner sc) {
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Age: ");
        age = sc.nextInt();
        sc.nextLine(); // clear buffer
    }
    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Employee extends Person {
    int empId;
    double salary;

    void getEmployeeData(Scanner sc) {
        System.out.print("Enter Employee ID: ");
        empId = sc.nextInt();
        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();
    }
    void displayEmployee() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Salary: " + salary);
    }
}
interface Bank {
    void getBankDetails(Scanner sc);
    void displayBankDetails();
}
class Manager extends Employee implements Bank {
    String bankName;
    String branch;

    public void getBankDetails(Scanner sc) {
        sc.nextLine(); // clear buffer
        System.out.print("Enter Bank Name: ");
        bankName = sc.nextLine();
        System.out.print("Enter Branch: ");
        branch = sc.nextLine();
    }
    public void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Branch: " + branch);
    }
    void displayAll() {
        displayPerson();
        displayEmployee();
        displayBankDetails();
    }
}
public class bankEmployee{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Manager m = new Manager();

        System.out.println("=== Enter Person Details ===");
        m.getPersonData(sc);

        System.out.println("=== Enter Employee Details ===");
        m.getEmployeeData(sc);

        System.out.println("=== Enter Bank Details ===");
        m.getBankDetails(sc);

        System.out.println("\n=== Display Details ===");
        m.displayAll();
    }
}