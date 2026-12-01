package Basic_Sorting;

import java.util.ArrayList;

public class UnionTwoSortedArray {

	public static void main(String[] args) {
		int[]nums1= {1, 2, 3, 4, 5};
		int[]nums2= {1, 2, 3, 6, 7};
		ArrayList<Integer> result = new ArrayList<>();

        int i=0;
        int j=0;
        while(i<nums1.length && j<nums2.length){
            if(nums1[i]==nums2[j] ) {
              if (result.isEmpty() || result.get(result.size() - 1) != nums1[i]) {
                    result.add(nums1[i]);
                }
                i++;
                j++;
            }
            
            else if(nums1[i]<nums2[j]) i++;
            else if(nums1[i]>nums2[j]) j++;
        }

        int[] ans = new int[result.size()];

        for (int k = 0; k < result.size(); k++) {
            ans[k] = result.get(k);
        }

        //
        while(i<nums1.length) {
        	result.add(nums1[i]);
        	i++;
        }
        while(i<nums2.length) {
        	result.add(nums2[j]);
        	j++;
        }
System.out.println(result);

	}
}
