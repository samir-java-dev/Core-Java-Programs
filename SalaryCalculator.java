   //Employee Salary and Net Pay Calculator using Scanner
   
 import java.util.Scanner;

 public class SalaryCalculator
{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
	System.out.println("Employee Name: ");
		String employeeName = sc.nextLine();
	
	System.out.println("Employee ID: ");
		int employeeId = sc.nextInt();
     
	 System.out.println("Basic Salary: ");
		 double basicSalary = sc.nextDouble();
	 
	 System.out.println("Bonus Amount: ");
		 double bonusAmount = sc.nextDouble();
		 
      
	  double grossSalary = basicSalary + bonusAmount;
	  
	  double Pf = grossSalary * 0.12;
	  
	  double totalSalary = grossSalary - Pf;
	  
	  System.out.print("Employee Name: " + employeeName + "\nEmployee ID: " + employeeId + "\nBasic Salary: " + basicSalary + "\nBonus Amount: " + bonusAmount + "\nGross Salary: " + grossSalary + "\nPF: " + Pf + "\nTotal Salary: " + totalSalary);
		 
	 
	 
		 
	} 
}