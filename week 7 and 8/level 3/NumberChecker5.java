public class NumberChecker5 {

    public static int sumDiv(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++)
            if (n % i == 0) sum += i;
        return sum;
    }

    public static boolean isPerfect(int n) {
        return sumDiv(n) == n;
    }

    public static boolean isAbundant(int n) {
        return sumDiv(n) > n;
    }

    public static boolean isDeficient(int n) {
        return sumDiv(n) < n;
    }

    public static int fact(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++) f *= i;
        return f;
    }

    public static boolean isStrong(int n) {
        int sum = 0, temp = n;
        while (temp != 0) {
            sum += fact(temp % 10);
            temp /= 10;
        }
        return sum == n;
    }
}