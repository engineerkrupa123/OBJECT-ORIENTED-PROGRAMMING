import transaction.Account;
import reports.TransactionReport;
public class Main{
public static void main(String[] args){
Account a =new Account(101,5000);
a.deposit(1000);
a.withdraw(2000);
TransactionReport r=new TransactionReport();
r.generateReport(a);
System.out.println("Krupa H Reddy , USN-1WN25CS114");
}
}