package BinarySearch;

public class BinarySearchExample {


    public static int binarySearch(int[] arr, int target) {

        int lo = 0;
        int hi = arr.length - 1;

        while (lo <= hi) {

            int mid = lo + (hi - lo) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (arr[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60};
        int target = 40;

        int result = binarySearch(arr, target);

        System.out.println("Target: " + target);
        System.out.println("Index: " + result);
    }
}



