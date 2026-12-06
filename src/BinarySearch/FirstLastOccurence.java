package BinarySearch;

public class FirstLastOccurence {

	public static void main(String[] args) {
		
		int[]arr= {2,3,4,6,7,8,77,77,77,88,99,};
		int target=77;
		int n=arr.length;
		int hi=n-1;
		int lo=0;
		int idx=-1;
		int idx2=-1;
		while(lo<=hi) {
			int mid= (lo+hi)/2;
			if(arr[mid]> target) hi=mid-1;
			else if(arr[mid] < target) lo=mid+1;
			
			else // arr[mid]== target {
			{
				 idx=mid;
				hi=mid-1;
			}
		}
		hi=n-1;
		while(lo<=hi) {
			int mid= (lo+hi)/2;
			if(arr[mid]> target) hi=mid-1;
			else if(arr[mid] < target) lo=mid+1;
			
			else // arr[mid]== target {
			{
				 idx2=mid;
				lo=mid+1;
			}
		}

		System.out.println(idx);
		System.out.println(idx2);

	}
}
