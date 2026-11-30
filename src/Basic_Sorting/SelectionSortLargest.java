package Basic_Sorting;

public class SelectionSortLargest {

	public static void main(String[] args) {
		int []arr= {5,-2,6,7,2,0,7,2};
		int n=arr.length;
        
		for(int i=0;i<n-1;i++) {
			int mindex=0;
			int max=Integer.MIN_VALUE;
;
			for(int j=0;j<n-i;j++) {
				 
				if(max<arr[j]) {
					max=arr[j];
					mindex=j;
				}
			}
			
			int temp=arr[n-1-i];
			arr[n-1-i]=arr[mindex];
			arr[mindex]=temp;
		}
		for(int ele:arr) {
			System.out.print(ele+" ");
		}
	}
}
