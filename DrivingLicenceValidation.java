import java.util.Scanner;
class UnderAgeException extends Exception {
    public UnderAgeException(String message) {
        super(message);
    }
}

public class DrivingLicenceValidation {
    static void checkAge(int age) throws UnderAgeException {
        if (age < 18) {
            throw new UnderAgeException("Not Eligible for Driving Licence");
        } else {
            System.out.println("Eligible for Driving Licence.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter applicant's age: ");
        int age = sc.nextInt();

        try {
            checkAge(age);
        } catch (UnderAgeException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        } finally {
            sc.close();
        }
        System.out.println("Krupa H Reddy,USN-1WN25CS114");
    }
}