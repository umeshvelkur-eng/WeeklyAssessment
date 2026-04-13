public class NumberChecker2 {

    public static int sumDigits(int[] d) {
        int s = 0;
        for (int i : d) s += i;
        return s;
    }

    public static double squareSum(int[] d) {
        double s = 0;
        for (int i : d) s += Math.pow(i, 2);
        return s;
    }

    public static boolean isHarshad(int n, int sum) {
        return n % sum == 0;
    }

    public static int[][] frequency(int[] d) {
        int[][] f = new int[10][2];

        for (int i = 0; i < 10; i++) f[i][0] = i;

        for (int digit : d)
            f[digit][1]++;

        return f;
    }
}