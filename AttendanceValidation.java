import java.util.Scanner;
class InsufficientAttendanceException extends Exception {
    public InsufficientAttendanceException(String message) {
        super(message);
    }
}
public class AttendanceValidation {
    static void checkAttendance(double percentage) throws InsufficientAttendanceException {
        if (percentage < 75.0) {
            throw new InsufficientAttendanceException("Insufficient Attendance");
        } else {
            System.out.println("Attendance validated successfully. You are eligible.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student's attendance percentage: ");
        double attendance = sc.nextDouble();

        try {
            checkAttendance(attendance);
        } catch (InsufficientAttendanceException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        } finally {
            sc.close();
        }
        System.out.println("Krupa H Reddy,USN-1WN25CS114");
    }
}