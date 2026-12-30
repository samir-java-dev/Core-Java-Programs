    //Bank Loan Total Interest and Monthly EMI Calculator

import java.util.Scanner;

public class LoanCalculator
{
	
public static void main(String[] args){
	Scanner sc = new Scanner(System.in);

System.out.println("Customer Name: ");
	String customerName = sc.nextLine();

System.out.println("Loan Amount: ");
	double loanAmount = sc.nextDouble();

System.out.println("Annual Interest Rate: ");
	double interestRate = sc.nextDouble();

System.out.println("Loan Tenure in years: ");
	int tenureYears = sc.nextInt();

double totalInterest = loanAmount * interestRate * tenureYears / 100;

double totalPayable = loanAmount + totalInterest;

int totalMonths = tenureYears * 12;

double monthlyEmi = totalPayable / totalMonths;

System.out.print("Customer Name: " + customerName + "\nLoan Amount: " + loanAmount + "\nAnnual Interest Rate: " + interestRate + 
                 "\nLoan Tenure in years: " + tenureYears + "\nTotal Interest: " + totalInterest + 
                  "\nTotal Payable Amount: " + totalPayable + "\nTotal Months: " + totalMonths + "\nMonthly EMI: " + monthlyEmi);
}

}



	
	
