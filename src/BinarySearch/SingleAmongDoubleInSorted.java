package BinarySearch;

public class SingleAmongDoubleInSorted {
	public static void main(String[] args) {
		
		 int []arr= {0,2,3,4,5,2,2,0};
		 int n= arr.length;
	        int lo=0;
	        int hi= n-1;
	        if(n==1) System.out.println(arr[0]);
	        if(arr[n-1] != arr[n-2])System.out.println(arr[n-1]);

	        if(arr[0] != arr[1]) return arr[0];
	        while(lo<=hi){
	            int mid= lo + (hi-lo)/2;
	            if(arr[mid] !=arr[mid-1] && arr[mid]!= arr[mid+1]) return arr[mid];
	            int f=mid, s=mid;
	            if(arr[mid]==arr[mid-1]) f= mid-1;
	            else s= mid+1;
	            int leftCount= f-lo;
	            int rightCount= hi=s;
	            if(leftCount %2==0) lo= s+1;
	            else hi=f-1;
	        }

}
