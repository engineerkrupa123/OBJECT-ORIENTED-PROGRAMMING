import java.util.Scanner;
class SeatAlreadyBookedException extends Exception{
SeatAlreadyBookedException(String msg){
super(msg);
}
}
public class Reservation{
boolean seats[]=new boolean[5];
void reserveSeat(int n) throws SeatAlreadyBookedException{
if(n<1||n>5){
throw new IllegalArgumentException("Invalid seat number!");
}
if(seats[n-1]){
throw new SeatAlreadyBookedException("Seat already booked!");
}
seats[n-1]=true;
System.out.println("Seat reserved successfully");
}
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
Reservation r=new Reservation();
System.out.println("---Welcome to Seat Reservation Booking System---");
while(true){
System.out.print("Enter seat number(1-5) or 0 to exit:");
try{
if(!sc.hasNextInt()){
sc.nextLine();
throw new IllegalArgumentException("Incorrect input!Enter an integer:");
}
int n=sc.nextInt();
if(n==0){
System.out.println("Exiting....");
break;
}
r.reserveSeat(n);
}
catch(SeatAlreadyBookedException e){
System.out.println(e.getMessage());
}
catch(IllegalArgumentException e){
System.out.println(e.getMessage());
}
finally{
System.out.println("Transaction completed!");
}
}
System.out.println("Krupa H Reddy,USN-1WN25CS114");
sc.close();
}
}