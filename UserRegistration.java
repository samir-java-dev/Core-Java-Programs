import java.util.Scanner;

public class UserRegistration {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Full Name: ");
		String fullName = sc.nextLine();
	
	System.out.println("Enter Age: ");
		 int age = sc.nextInt();
	
	System.out.println("Enter Gender: ");
		 char gender = sc.next().charAt(0);
	
	System.out.println("Amount Balance: ");
	    double amountBalance = sc.nextDouble();
		
	System.out.println("Full name : " + fullName  +  "\nAge: " + age  + "\nGender: " + gender  +  "\nAmount Balance: " + amountBalance);
	

		 
		
	
	
	
	
			
			
	}
}
