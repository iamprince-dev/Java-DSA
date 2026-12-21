package BinarySearch;

public class ArrangingCoins {

    public int sqrt(long n) {

        long lo = 0, hi = n;

        while (lo <= hi) {

            long mid = lo + (hi - lo) / 2;

            if (mid * mid == n)
                return (int) mid;

            else if (mid * mid > n)
                hi = mid - 1;

            else
                lo = mid + 1;
        }

        return (int) hi;
    }

    public int arrangeCoin(int n) {
        return (sqrt(8L * n + 1) - 1) / 2;
    }

    public static void main(String[] args) {

        ArrangingCoins obj = new ArrangingCoins();

        int n = 8;

        int result = obj.arrangeCoin(n);

        System.out.println("Total Coins: " + n);
        System.out.println("Complete Rows: " + result);
    }
}