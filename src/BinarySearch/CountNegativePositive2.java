package BinarySearch;

public class CountNegativePositive2 {

    public static void main(String[] args) {

        int[] arr = {-5,-4,-3,-2,-1,0,0,1,2,3,4};

        int n = arr.length;

        int lo = 0;
        int hi = n - 1;

        int negativeCount = n;

        // First non-negative element
        while(lo <= hi) {

            int mid = (lo + hi) / 2;

            if(arr[mid] >= 0) {
                negativeCount = mid;
                hi = mid - 1;
            }
            else {
                lo = mid + 1;
            }
        }

        lo = 0;
        hi = n - 1;

        int firstPositiveIndex = n;

        // First positive element
        while(lo <= hi) {

            int mid = (lo + hi) / 2;

            if(arr[mid] > 0) {
                firstPositiveIndex = mid;
                hi = mid - 1;
            }
            else {
                lo = mid + 1;
            }
        }

        int positiveCount = n - firstPositiveIndex;

        System.out.println(Math.max(negativeCount, positiveCount));
    }
}