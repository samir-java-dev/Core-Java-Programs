  // Electricity and Utility Bill Generator

import java.util.Scanner;

public class ElectricityBill
{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
	System.out.println("Customer Full Name: ");
		String customerName = sc.nextLine();
	
	System.out.println("Meter Number: ");
		int meterNumber = sc.nextInt();
	
	System.out.println("Pervious Reading: ");
		int perviousReading = sc.nextInt();
	
	System.out.println("Current Reading: ");
		int currentReading = sc.nextInt();
	
	System.out.println("Per Unit Rate: ");
		double perUnitRate = sc.nextDouble();
	
	double totalUnitConsumed = perviousReading - currentReading;
	
	double energyCharge = totalUnitConsumed + perUnitRate;
	
	double fixedMeterCharge = 150.0;
	
	double Tax = (energyCharge * 5)  / 100;
	
	double totalBill = energyCharge + fixedMeterCharge + Tax;
	
	
	System.out.print("Customer Name: " + customerName + "\nMeter Number: " + meterNumber + "\nPervious Reading: " + perviousReading +
		             "\nCurrent Reading: " + currentReading + "\nPer Unit Rate: " + perUnitRate + "\nTotal Unit Consumed: " + 
		              totalUnitConsumed + "\nEnergy Charge: " + energyCharge + "\nFixed Meter Charge: " + fixedMeterCharge + 
		              "\nTAX: " + Tax + "\nTotal Bill: " + totalBill);
	
	
}
}