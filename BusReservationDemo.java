
class BusReservation {

    private boolean seatAvailable = true;

    public void bookSeatWithoutSync(String customer) {

        if (seatAvailable) {
            System.out.println(customer +
                    " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            seatAvailable = false;

            System.out.println(customer +
                    " successfully booked the seat.");
        } else {
            System.out.println(customer +
                    " failed! Seat already booked.");
        }
    }

    public synchronized void bookSeatWithSync(String customer) {

        if (seatAvailable) {
            System.out.println(customer +
                    " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            seatAvailable = false;

            System.out.println(customer +
                    " successfully booked the seat.");
        } else {
            System.out.println(customer +
                    " failed! Seat already booked.");
        }
    }

    public void resetSeat() {
        seatAvailable = true;
    }
}

public class BusReservationDemo {

    public static void main(String[] args)
            throws InterruptedException {

        BusReservation bus = new BusReservation();

        System.out.println("=== WITHOUT SYNCHRONIZATION ===");

        Thread t1 = new Thread(() ->
            bus.bookSeatWithoutSync("Customer 1"));

        Thread t2 = new Thread(() ->
            bus.bookSeatWithoutSync("Customer 2"));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        bus.resetSeat();

        System.out.println("\n=== WITH SYNCHRONIZATION ===");

        Thread t3 = new Thread(() ->
            bus.bookSeatWithSync("Customer 1"));

        Thread t4 = new Thread(() ->
            bus.bookSeatWithSync("Customer 2"));

        t3.start();
        t4.start();

        t3.join();
        t4.join();
        System.out.println("NAME-KRUPA H REDDY,USN-1WN25CS114");
    }
}
