package BinarySearch;

import java.util.ArrayList;

public class LastOccurence {
	
		public static void main(String[] args) {
			int []arr= {1,1,2,2,2,3,4,5,5,5,6,7,8};
			 ArrayList<Integer> result = new ArrayList<>();

			int n=arr.length;
			int target=5;
			int []brr=new int[2];
			int i=0;
			int j=0;
			int lo=0,hi=n-1;
			int idx=-1;
			int idxL=-1;
			while(lo<=hi) {
			int mid=(lo+hi)/2;
				if(arr[mid]==target) {
					idxL=mid;
					result.add(idxL);
					lo=mid+1;
								}
				
								
				 else if (arr[mid] > target) hi=mid-1;
				 else lo=mid+1;
			}
			System.out.println(idx);
			
		}
	}


