import java.util.Scanner;
class Company {
    String companyName;

    void getCompany(Scanner sc) {
        sc.nextLine();
        System.out.print("Enter Company Name: ");
        companyName = sc.nextLine();
    }
}
class Employee extends Company {
    String empName;
    int empId;

    void getEmployee(Scanner sc) {
        System.out.print("Enter Employee Name: ");
        empName = sc.nextLine();
        System.out.print("Enter Employee ID: ");
        empId = sc.nextInt();
    }
}
interface Bonus {
    void getBonus(Scanner sc);
}
class ProjectManager extends Employee implements Bonus {
    int bonus;
    String project;

    public void getBonus(Scanner sc) {
        System.out.print("Enter Bonus: ");
        bonus = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Project Name: ");
        project = sc.nextLine();
    }
    void display() {
        System.out.println("Company: " + companyName);
        System.out.println("Employee: " + empName);
        System.out.println("ID: " + empId);
        System.out.println("Project: " + project);
        System.out.println("Bonus: " + bonus);
    }
}
public class companySystem{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ProjectManager pm = new ProjectManager();

        pm.getCompany(sc);
        pm.getEmployee(sc);
        pm.getBonus(sc);

        pm.display();
    }
}