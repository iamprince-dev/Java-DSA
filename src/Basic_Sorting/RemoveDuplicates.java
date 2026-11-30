package Basic_Sorting;

public class RemoveDuplicates {

	public static void main(String[] args) {
		int[]arr= {1,1,2,3,4,4,5};
		
		int n=arr.length;
		int j=0;
		for(int i=0;i<n-1;i++) {
			if(arr[i]==arr[i+1]) {
				int temp=arr[i];
				arr[i]=arr[j];
			j++;	
			}
			
		}
		for(int ele:arr) {
			System.out.print(ele+" ");
		}
	}
}
