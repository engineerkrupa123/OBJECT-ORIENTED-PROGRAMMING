package reports;
import transaction.Account;
public class TransactionReport{
public void generateReport(Account a){
System.out.println("\n---Transaction Report---\n");
System.out.println("Account Number:"+a.accountNumber);
System.out.println("Balance:"+a.balance);
System.out.println("Krupa H Reddy , USN-1WN25CS114");
}
}