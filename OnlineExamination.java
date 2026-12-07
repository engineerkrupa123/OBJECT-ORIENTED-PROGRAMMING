
import java.util.Scanner;
enum Result {
    PASS, FAIL, ABSENT
}
class Student {
    String USN;
    String Name;
    Integer Marks;
    Result ResultStatus;
    void calculateResult() {
        int m = Marks;

        if (m == -1) {
            ResultStatus = Result.ABSENT;
        } else if (m >= 40) {
            ResultStatus = Result.PASS;
        } else {
            ResultStatus = Result.FAIL;
        }
    }
    void displayResult() {
        System.out.println("\n----- Examination Result -----");
        System.out.println("USN          : " + USN);
        System.out.println("Name         : " + Name);
        System.out.println("Marks        : " + Marks);
        System.out.println("Result Status: " + ResultStatus);
    }
}
public class OnlineExamination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();
        System.out.print("Enter USN: ");
        s.USN = sc.nextLine();

        System.out.print("Enter Student Name: ");
        s.Name = sc.nextLine();

        System.out.print("Enter Marks (-1 if Absent): ");
        int marks = sc.nextInt();
        s.Marks = marks;
        s.calculateResult();
        s.displayResult();
        System.out.println("NAME-KRUPA H REDDY,USN-1WN25CS114");
        sc.close();
    }
}
