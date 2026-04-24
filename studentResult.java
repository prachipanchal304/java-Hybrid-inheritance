import java.util.Scanner;
class Student {
    int rollNo;
    String name;

    void getStudent(Scanner sc) {
        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }
    void displayStudent() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }
}
class Marks extends Student {
    int m1, m2, m3;

    void getMarks(Scanner sc) {
        System.out.print("Enter Marks (3 subjects): ");
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();
    }
    int total() {
        return m1 + m2 + m3;
    }
}
interface Sports {
    void getSportsMarks(Scanner sc);
}
class Result extends Marks implements Sports {
    int sportsMarks;

    public void getSportsMarks(Scanner sc) {
        System.out.print("Enter Sports Marks: ");
        sportsMarks = sc.nextInt();
    }
    void displayResult() {
        displayStudent();
        int totalMarks = total() + sportsMarks;
        System.out.println("Total Marks: " + totalMarks);
    }
}
public class studentResult{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Result r = new Result();

        System.out.println("=== Enter Student Details ===");
        r.getStudent(sc);

        System.out.println("=== Enter Marks ===");
        r.getMarks(sc);

        System.out.println("=== Enter Sports Marks ===");
        r.getSportsMarks(sc);

        System.out.println("\n=== Final Result ===");
        r.displayResult();
    }
}