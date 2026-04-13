public class NumberChecker1 {

    public static int countDigits(int n) {
        int c = 0;
        while (n != 0) { c++; n /= 10; }
        return c;
    }

    public static int[] getDigits(int n) {
        int count = countDigits(n);
        int[] d = new int[count];

        for (int i = 0; i < count; i++) {
            d[i] = n % 10;
            n /= 10;
        }
        return d;
    }

    public static boolean isDuck(int[] d) {
        for (int i : d)
            if (i == 0) return true;
        return false;
    }

    public static boolean isArmstrong(int n, int[] d) {
        int sum = 0;
        for (int i : d)
            sum += Math.pow(i, d.length);
        return sum == n;
    }

    public static int[] largestTwo(int[] d) {
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;

        for (int i : d) {
            if (i > max1) {
                max2 = max1;
                max1 = i;
            } else if (i > max2 && i != max1) {
                max2 = i;
            }
        }
        return new int[]{max1, max2};
    }
}