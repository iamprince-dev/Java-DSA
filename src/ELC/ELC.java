package ELC;

import java.util.Scanner;

import BLC.BLC;
import BLC.Calculator;
import BLC.Discount;
import BLC.Grade;
import BLC.Hotel;

public class ELC {
   public static void main(String[] args) {
	
//	   BLC obj=new BLC();
//	   int result= obj.getSumOfDigit(15);
//	   System.out.println(result);
	   
//	   Calculator aobj= new Calculator();
//	   System.out.println(aobj.add(10, 5));
//	   System.out.println(aobj.sub(10, 5));
//	   System.out.println(aobj.mul(10, 5));
//	   System.out.println(aobj.div(10, 5));

//	   Grade bobj= new Grade();
//	System.out.println(bobj.calculateGrade(20.5));  
	
//	Discount cobj= new Discount();
//	int bill= 3500;
//	System.out.println(" Customer Name : Ravi");
//	System.out.println(" Original Bill: 3500.0\n");
//	System.out.println(" Bill after discount :"+cobj.calculateDiscount(3500));
	   
	   
	   Scanner sc=new Scanner(System.in);
	   
	   System.out.println("Enter name of customer :");
	   
	   String name= sc.nextLine();
	   
	   System.out.println("Enter the hotel name :");
	   String hotel= sc.nextLine();
	   
	   System.out.println("Enter Room Rate per Day: ");
	   double rate= sc.nextInt();
	   
	   System.out.println("Enter Number of Days Stayed: ");
	   int dy= sc.nextInt();
	   
	   Hotel aobj= new Hotel();
	   
	   double finalBill= aobj.calculateTotalAmount(rate,dy);
	   
	   System.out.println("----- HOTEL BOOKING SUMMARY ----- \n");
	   
	   System.out.println("Customer Name"+name);
	   System.out.println("Hotel Name"+hotel);
	   
	   System.out.println("Room Rate (per day): ₹"+rate);
	   System.out.println("Days Stayed       : "+dy);
	   System.out.println("Total Amount      : ₹"+(rate*dy));

	    
	   
	   
	   System.out.println("Amount after Discount: ₹"+finalBill);
}
}
