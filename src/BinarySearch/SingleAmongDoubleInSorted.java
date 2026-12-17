package BinarySearch;

public class SingleAmongDoubleInSorted {
	public static void main(String[] args) {
		
		 int []arr= {0,2,3,4,5,2,2,0};
		 int n=arr.length;
		 int peak =0;
		 for(int i=0; i<n-1;i++) {
			 if(arr[i] > arr[i+1] && arr[i] > arr[i-1]) peak=i;
		 }
		 System.out.println(peak);
		}

}
