package BLC;

public class Discount {
  public static double calculateDiscount(double billAmount) {
	double discount=0;
	 double value=0;
	if( billAmount >= 5000) {
		discount= billAmount*.20;
	}
	else if(billAmount >= 3000) {
		discount= billAmount*.15;
	}
	  
	else if(billAmount >= 1000) {
		discount= billAmount*.10;
	}
	
	else {
		discount= billAmount*.05;
	}
	
	 value= billAmount-discount;
	 
	 return value;
  }
  
  
}

  

