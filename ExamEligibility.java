import java.util.Scanner;
class NotEligibleForExamException extends Exception {
    public NotEligibleForExamException(String message) {
        super(message);
    }
}

public class ExamEligibility {
    static void checkEligibility(int internalMarks) throws NotEligibleForExamException {
        if (internalMarks < 40) {
            throw new NotEligibleForExamException("Not Eligible for Examination");
        } else {
            System.out.println("Eligible for Examination.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student's internal marks: ");
        int marks = sc.nextInt();

        try {
            checkEligibility(marks);
        } catch (NotEligibleForExamException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        } finally {
            sc.close();
        }
        System.out.println("Krupa H Reddy,USN-1WN25CS114");
    }
}