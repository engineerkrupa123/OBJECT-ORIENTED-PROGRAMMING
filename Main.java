abstract class EnergySource{
int sourceID;
String sourceName;
double energyGenerated;
EnergySource(int id,String name,double energy){
sourceID=id;
sourceName=name;
energyGenerated=energy;
}
abstract double calculateEfficiency();
void displayDetails(){
System.out.println("SourceID:"+sourceID);
System.out.println("Source Name:"+sourceName);
System.out.println("Energy Generated:"+energyGenerated+" kWh");
System.out.println("Efficiency:"+calculateEfficiency()+"%");
}
}
class SolarEnergy extends EnergySource{
SolarEnergy(int id,String name,double energy){
super(id,name,energy);
}
@Override
double calculateEfficiency(){
return(energyGenerated/5000)*100;
}
}
class WindEnergy extends EnergySource{
WindEnergy(int id,String name,double energy){
super(id,name,energy);
}
@Override
double calculateEfficiency(){
return(energyGenerated/8000)*100;
}
}
public class Main{
public static void main(String[] args){
EnergySource source;
source=new SolarEnergy(101,"SolarPanel",4000);
source.displayDetails();
System.out.println();
source=new WindEnergy(102,"WindTurbine",6000);
source.displayDetails();
System.out.println("Krupa H Reddy,USN-1WN25CS114");
}
}


