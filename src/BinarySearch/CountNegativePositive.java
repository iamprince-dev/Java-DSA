package BinarySearch;

public class CountNegativePositive {

	public static void main(String[] args) {
		int [] nums= {};
		int n = nums.length;

        // First non-negative element
        int lo = 0, hi = n - 1;
        int neg = n;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] >= 0) {
                neg = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        // First positive element
        lo = 0;
        hi = n - 1;
        int pos = n;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] > 0) {
                pos = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        int positiveCount = n - pos;

        System.out.println(Math.max(neg, positiveCount));

	}
}
