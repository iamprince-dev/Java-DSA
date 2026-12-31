package Basics;

public class IsBounci {
  public static void main(String[] args) {
	  
	  boolean increase=false;
	  boolean decrease= false;
	  
	  int num= 54321;
	  
	  while(num!=0) {
		int f=num%10;
		int s= (num/10)%10;
		
		if(f<s) {
			decrease=true;
		}
		
		else if(f>s) {
			increase= true;
		}
		
				
		num=num/10;
		  
	  }
	  
	  if(increase && decrease) {
		  System.out.println("Bounci Number");
	  }
	  
	  else {
		  System.out.println(" Not a Bounci");
	  }
	
}
  
  
}
