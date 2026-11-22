import java.util.Scanner;
public class EmailOperations
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter student email address:");
String email=sc.nextLine();
System.out.println("Length of email:"+email.length());
String trimmedEmail=email.trim();
int position=trimmedEmail.indexOf('@');
if(position==-1)
{
System.out.println("Invalid email address");
sc.close();
return;
}
String username=trimmedEmail.substring(0,position);
System.out.println("Username:"+username);
String domain=trimmedEmail.substring(position+1);
System.out.println("Domain:"+domain);
if(domain.equalsIgnoreCase("bmsce.ac.in")){
System.out.println("Belongs to BMSCE");
}
else{
System.out.println("Does not belong to BMSCE");
}
String lowerEmail=trimmedEmail.toLowerCase();
System.out.println("Lowercase email:"+lowerEmail);
System.out.println("Enter registration number or prefix:");
String prefix=sc.nextLine();
if(trimmedEmail.startsWith(prefix))
{
System.out.println("Email starts with the given prefix");
}
else{
System.out.println("Email doesnot start with the given prefix");
}
if(trimmedEmail.endsWith("bmsce.ac.in")){
System.out.println("Email ends with the valid domain");
}
else{
System.out.println("Email doesnot end with the valid domain");
}
String updatedEmail=trimmedEmail.replace("bmsce.ac.in","cse.bmsce.ac.in");
System.out.println("Updated email:"+updatedEmail);
System.out.println("Enter the character or sequence to search");
String sequence=sc.nextLine();
if(trimmedEmail.contains(sequence))
{
System.out.println("Email contains the given sequence");
}
else{
System.out.println("Email doesnot contain the given sequence");
}
System.out.println("Trimmed email:"+trimmedEmail);
System.out.println("Enter another email address");
String email2=sc.nextLine();
if(trimmedEmail.equalsIgnoreCase(email2.trim()))
{
System.out.println("Both email addresses are identical");
}
else{
System.out.println("Both email addresses are distinct");
}
System.out.println("Krupa H Reddy,USN-1WN25CS114");
sc.close();
}
}






