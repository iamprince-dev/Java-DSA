package BinarySearch;

public class SingleAmongDoubleInSorted {

    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 3, 3, 4, 4, 5, 5,6,6};

        int n = arr.length;
        int lo = 0;
        int hi = n - 1;

        if (n == 1) {
            System.out.println(arr[0]);
        } 
        else if (arr[0] != arr[1]) {
            System.out.println(arr[0]);
        } 
        else if (arr[n - 1] != arr[n - 2]) {
            System.out.println(arr[n - 1]);
        } 
        else {

            while (lo <= hi) {

                int mid = lo + (hi - lo) / 2;

                if (arr[mid] != arr[mid - 1] &&
                    arr[mid] != arr[mid + 1]) {

                    System.out.println(arr[mid]);
                    break;
                }

                int f = mid;
                int s = mid;

                if (arr[mid] == arr[mid - 1]) {
                    f = mid - 1;
                } else {
                    s = mid + 1;
                }

                int leftCount = f - lo;
                int rightCount = hi - s;

                if (leftCount % 2 == 0) {
                    lo = s + 1;
                } else {
                    hi = f - 1;
                }
            }
        }
    }
}