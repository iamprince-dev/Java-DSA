package BinarySearch;

public class singleNonDuplicate {
public static void main(String[] args) {
	

	int []nums= {1,1,2,3,3,4,4,5,5};
    int lo = 0;
    int hi = nums.length - 1;

    while(lo < hi) {

        int mid = lo + (hi - lo) / 2;

        // Make mid even
        if(mid % 2 == 1) {
            mid--;
        }

        if(nums[mid] == nums[mid + 1]) {
            lo = mid + 2;
        }
        else {
            hi = mid;
        }
    }

    System.out.println(nums[lo]);
}
}
