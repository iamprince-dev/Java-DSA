package BinarySearch;

import java.util.Scanner;

public class Search2DMatrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] mat = {
            {1, 3, 5},
            {7, 9, 11},
            {13, 15, 17}
        };

        System.out.print("Enter target: ");
        int tar = sc.nextInt();

        int rows = mat.length;
        int cols = mat[0].length;

        int lo = 0, hi = rows * cols - 1;

        while (lo <= hi) {

            int mid = lo + (hi - lo) / 2;

            int midRow = mid / cols;
            int midCols = mid % cols;

            if (mat[midRow][midCols] == tar) {
                System.out.println("Target found");
                return;
            }
            else if (mat[midRow][midCols] > tar) {
                hi = mid - 1;
            }
            else {
                lo = mid + 1;
            }
        }

        System.out.println("Target not found");

        sc.close();
    }
}