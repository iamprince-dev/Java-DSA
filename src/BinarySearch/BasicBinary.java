package BinarySearch;

public class BasicBinary {

	public static void main(String[] args) {
		int []arr= {-1,0,3,5,9,9,9,9,9,9,9,9,9,12};
		int target=9;
		int n=arr.length;
		int lo=0,hi=n-1;
				
		while(lo<=hi) {
			int mid= (lo+hi)/2;

			if(arr[mid]== target) {
				System.out.println(mid);
				break;
			}
			else if(arr[mid]>target) hi = mid-1;
			else lo=mid+1;
		}
	}
}
