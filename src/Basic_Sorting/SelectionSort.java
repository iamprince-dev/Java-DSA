package Basic_Sorting;

public class SelectionSort {

	public static void main(String[] args) {
		int []arr= {5,-2,6,7,2,0,7,2};
		int n=arr.length;
		
		
		for(int i=0;i<n-1;i++) {
		int min=Integer.MAX_VALUE;
		int mindex=-1;
			for(int j=i;j<n;j++) {
				
				if(min>arr[j]) {
					min=arr[j];
					mindex=j;
				}
			}
			
			
			int temp=arr[i];
			arr[i]=arr[mindex];
			arr[mindex]=temp;

		}
					
		for(int ele:arr) {
			System.out.print(ele+" ");
		}
	}
}
