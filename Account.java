package transaction;
public class Account{
public int accountNumber;
public double balance;
public Account(int accountNumber,double balance){
this.accountNumber=accountNumber;
this.balance=balance;
}
public void deposit(double amount){
balance=balance+amount;
System.out.println("Deposited:"+amount);
}
public void withdraw(double amount){
if(amount<=balance){
balance=balance-amount;
System.out.println("Withdrawn:"+amount);
}
else{
System.out.println("Insufficient Balance:");
System.out.println("Krupa H Reddy , USN-1WN25CS114");
}
}
}