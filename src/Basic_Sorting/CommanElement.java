package Basic_Sorting;

import java.util.ArrayList;
import java.util.Arrays;

public class CommanElement {

	public static void main(String[] args) {
	int	arr[]= {3,6,1,7,9,8,2,2};
    int brr[]= {9,7,3,4,9};		
    ArrayList<Integer> result = new ArrayList<>();

    
     Arrays.sort(arr);
     Arrays.sort(brr);
     int i=0;
     int j=0;
      while(i<arr.length && j<brr.length) {
    	  if(arr[i]==brr[j]) {
    		  result.add(arr[i]);
    		  j++;
    		  i++;
    	  }
    	  else if(arr[i]< brr[j]) i++;
    	  else if( arr[i] > brr[j]) j++;
      }
      System.out.println(result);

	}
}
