import java.util.Scanner;

public class BillGenerator
{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
	System.out.println("Customer Name: ");
		String customerName = sc.nextLine();
		
    System.out.println("Product Name: ");
		String productName  = sc.nextLine();
		
	System.out.println("Product Price: ");
		double productPrice = sc.nextDouble();
		
    System.out.println("Quantity: ");
	    int quanTity = sc.nextInt();
	
	double totalPrice = productPrice * quanTity;
	double gst = totalPrice * 0.18;
	
	double finalBill = totalPrice + gst;
	
	
		
    System.out.println("Customer Name: " + customerName + "\nProduct Name: " + productName +"\nProduct Price: " + productPrice + "\nQuantity: " + quanTity + "\nTotal Price: " + totalPrice + "\nGst: " + gst + "\nFinalBill: " + finalBill);
	
	
}

}