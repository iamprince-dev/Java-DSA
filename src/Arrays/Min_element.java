package Arrays;

import java.util.Scanner;

public class Min_element {
  public static void main(String[] args) {
	
		int []arr= {7,10,4,3,20,15};
		int n=arr.length;

	int min =Integer.MAX_VALUE;
	int min2=Integer.MAX_VALUE;

	int min3=Integer.MAX_VALUE;

	for(int i=0;i<n;i++) {
//		if(arr[i]<min) {i
//			min=arr[i];
//		}
		if(min>arr[i]) min=arr[i];
	}
		for(int i=0;i<n;i++) {
			if(arr[i] > min && arr[i] < min2)
		        min2 = arr[i];
				
        
	}
		for(int i=0;i<n;i++) {
			if(arr[i] > min2 && arr[i] < min3)
		        min3 = arr[i];
				
        
	}

	System.out.println( "Min elemnt: "+min3);
}
}
