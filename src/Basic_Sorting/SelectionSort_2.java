package Basic_Sorting;

public class SelectionSort_2 {

	public static void main(String[] args) {
		int []arr= {4,6,7,3,2,7,8,9};
		
		for(int i=1;i<arr.length;i++) {
			int j=i;
			while( j>0 && arr[j]<arr[j-1]) {
				int temp=arr[j];
				arr[j]=arr[j-1];
				arr[j-1]=temp;
				j--;
			}
		}
		for(int ele:arr) {
			System.out.print(ele+" ");
		}
	}
}
