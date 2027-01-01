package Basics;

public class happyNumber {

	public static void main(String[] args) {
		int n=83;
		isHappy(n);
		
	}
	
	
	public static void isHappy(int num) {
		
		while(num!=1 && num!=9) {
	//		isHappy(num);
			int sum=0;
			
			
			while(num!=0) {
				int digit= num%10;
				sum= sum+(digit*digit);
				num=num/10;
				
			}
			num=sum;
		
			
			
			
 		}
		
		if(num==1) {
			System.out.println("happy");
		}
		
		else {
			System.out.println("Unhappy");
		}
		

		
		
	}
	
}
