package BinarySearch;

public class DecBinarySearch {
   public static void main(String[] args) {
	

	int []arr= {100,97,82,76,66,52,43,35,29,13,5};
	int target=29;
	int n=arr.length;
	int lo=0;
	int hi=n-1;
	int idx=-1;
	
	while(lo<=hi) {
		int mid=(lo+hi)/2;
		if(arr[mid] == target) {
			idx=mid;
			break;
		}
		else if(arr[mid] > target) lo=mid+1;
		else hi=mid-1;
	}
	System.out.println(idx);
}
}