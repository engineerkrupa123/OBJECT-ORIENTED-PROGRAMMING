import java.util.Scanner;
class LowSalaryException extends Exception {
    public LowSalaryException(String message) {
        super(message);
    }
}

public class LoanValidation {
    static void validateLoan(double salary) throws LowSalaryException {
        if (salary < 15000) {
            throw new LowSalaryException("Loan Application Rejected: Monthly salary is below Rs. 15,000.");
        } else {
            System.out.println("Loan Application Approved!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter applicant's monthly salary (in Rs.): ");
        double salary = sc.nextDouble();

        try {
            validateLoan(salary);
        } catch (LowSalaryException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        } finally {
            sc.close();
        }
        System.out.println("Krupa H Reddy,USN-1WN25CS114");
    }
}