package Arrays;

import java.util.ArrayList;

public class MoveZero {

	public static void main(String[] args) {
		int[]arr= {0,1,0,3,5};
		int n=arr.length;
		int j=0;
		int zeros=0;
		ArrayList<Integer> nums = new ArrayList<>();
			
			for(int i=0;i<n;i++) {
				
				if(arr[i]==0) {
					zeros++;
				
				}
				if(arr[i]!=0) {
					nums.add(arr[i]);

				}
				arr[i]=0;
				
				// n times approach
				
//				if(arr[i]!=0){
//					if(i!=j) {
//			 
//						int temp=arr[i];
//						arr[i]=arr[j];
//						arr[j]=temp;
//					}
//					
//				
//				j++;
//				}
//			
				// n2 time

//			for(int j=0;j<n-1;j++) {
//				if(arr[j]==0) {
//					int temp=arr[j];
//					arr[j]=arr[j+1];
//					arr[j+1]=temp;
//				}
//			}
		}
			for(int i=0;i<n-zeros;i++) {
             arr[i]= nums.get(i);
			}
          for(int ele:arr) {
        	  System.out.print(ele +" ");
          }
	}
}
