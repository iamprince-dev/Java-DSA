package Arrays;

import java.util.Scanner;

public class Min_element {
  public static void main(String[] args) {
	
		int []arr= {7,10,4,3,20,15};
		int n=arr.length;

	int min =arr[0];
	int min2=arr[0];
	int min3=arr[0];
	for(int i=0;i<n;i++) {
//		if(arr[i]<min) {i
//			min=arr[i];
//		}
		if(min>arr[i]) min=arr[i];
	}
		for(int i=0;i<n;i++) {
			if(min2>arr[i]&& arr[i]!=min) min2=arr[i];
				
        
	}
		for(int i=0;i<n;i++) {
			if(min3>arr[i]&& arr[i]!=min2) min3=arr[i];
				
        
	}

	System.out.println( "Min elemnt: "+min3);
}
}
