package BLC;

public class Hotel {
	
	public static double calculateTotalAmount(double roomRate, int days) {
		
		
		
		double totalRent= roomRate*days;
		double finalBill=Hotel.calculateDiscountedAmount(days, totalRent);
		
		return finalBill;
	}
	

	
	
	
 public static double calculateDiscountedAmount(int days, double totalBill) {
	 
	 double value=0;
	 double discount=0.0;
	 
	 if(days >=1 && days<=2 ) {
		 discount=0.0;
	 }
	 
	 else if(days>=3 && days<=4) {
		 discount= totalBill*.05;
	 }
	 
	 else if(days>=5 && days<=9) {
		 discount= totalBill*.10;
	 }

	 else if(days>=10) {
		 discount= totalBill*.20;
	 }

	 value= totalBill-discount;
	 
	 return value;

	 
 }
   
}
