  // Student Result and Parcentage Calculator

import java.util.Scanner;

public class StudentResult
{

public static void main(String[] args){
	
     Scanner sc = new Scanner(System.in);
		
		System.out.println("Student Name: ");
			String studentName = sc.nextLine();
		
		System.out.println("Roll No: ");
			int rollNo = sc.nextInt();
			
	    System.out.println("Enter Math Marks: ");		
			double mathMarks = sc.nextDouble();
			
	    System.out.println("Enter Science Marks: ");
	        double scienceMarks = sc.nextDouble();
			
		System.out.println("Enter English Marks: ");
		    double englishMarks = sc.nextDouble();
		
		
		  
		
		double totalMarks = mathMarks + scienceMarks + englishMarks;
		
		double Parcenage = (totalMarks / 300) * 100;
		
		System.out.println("Student Name: " + studentName + "\nRoll No: " + rollNo + 
			               "\nMath Marks: " + mathMarks + "\nScience Marks: " + scienceMarks + "\nEnglish Marks: " +
			                englishMarks + "\nTotal Marks: " + totalMarks + "\nparcentage: " + Parcentage);
		
}
}