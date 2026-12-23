package Arrays;

public class program {
public static void main(String[] args) {
	

	int []arr= {456,-214748, 3648,1,2,3};
	int n=arr.length;
	int small= arr[0];

	
	for(int i=0; i<n-1;i++) {
			    if(arr[i] < small) {
	    	small= arr[i];
	    }
	}
	System.out.println(small);
	
}
}
