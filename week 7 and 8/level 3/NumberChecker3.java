public class NumberChecker3 {

    public static int[] reverse(int[] arr) {
        int[] r = new int[arr.length];

        for (int i = 0; i < arr.length; i++)
            r[i] = arr[arr.length - 1 - i];

        return r;
    }

    public static boolean isEqual(int[] a, int[] b) {
        if (a.length != b.length) return false;

        for (int i = 0; i < a.length; i++)
            if (a[i] != b[i]) return false;

        return true;
    }

    public static boolean isPalindrome(int[] d) {
        return isEqual(d, reverse(d));
    }
}