import java.util.Scanner;
interface ParkingCharge{
double calculateCharge();
void displayParkingDetails();
}
class VehicleParking{
String vehiclenumber,vehicleType;
int parkingHours;
void getDetails(Scanner sc){
System.out.println("Enter Vehicle Number:");
vehiclenumber=sc.next();
System.out.println("Enter Parking hours:");
parkingHours=sc.nextInt();
}
}
class TwoWheeler extends VehicleParking implements ParkingCharge{
public double calculateCharge(){
if(parkingHours<=2)
return parkingHours*20;
else
return 40+(parkingHours-2)*10;
}
public void displayParkingDetails(){
vehicleType="Two Wheeler";
System.out.println("Vehicle Number:"+ vehiclenumber);
System.out.println("Vehicle Type:"+ vehicleType);
System.out.println("Parking Hours:"+ parkingHours);
System.out.println("Total Charge: Rs"+ calculateCharge());
}
}
class FourWheeler extends VehicleParking implements ParkingCharge{
public double calculateCharge(){
if(parkingHours<=2)
return parkingHours*50;
else
return 100+(parkingHours-2)*30;
}
public void displayParkingDetails(){
vehicleType="Four Wheeler";
System.out.println("Vehicle Number:"+ vehiclenumber);
System.out.println("Vehicle Type:"+ vehicleType);
System.out.println("Parking Hours:"+ parkingHours);
System.out.println("Total Charge: Rs"+ calculateCharge());
}
}
public class Main2{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
ParkingCharge p;
System.out.println("1.Two Wheeler");
System.out.println("2.Four Wheeler");
System.out.println("Enter your choice");
int choice =sc.nextInt();
if(choice==1){
TwoWheeler bike =new TwoWheeler();
bike.getDetails(sc);
p=bike;
p.displayParkingDetails();
}
else if(choice==2){
FourWheeler car=new FourWheeler();
car.getDetails(sc);
p=car;
p.displayParkingDetails();
}
else{
System.out.println("Invalid Choice");
}
System.out.println("Krupa H Reddy,USN-1WN25CS114");
sc.close();
}
}






