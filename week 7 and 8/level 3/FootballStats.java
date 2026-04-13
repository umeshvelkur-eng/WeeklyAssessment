public class FootballStats {

    public static int[] generateHeights(int size) {
        int[] h = new int[size];
        for (int i = 0; i < size; i++) {
            h[i] = 150 + (int)(Math.random() * 101); // 150–250
        }
        return h;
    }

    public static int sum(int[] arr) {
        int s = 0;
        for (int i : arr) s += i;
        return s;
    }

    public static double mean(int[] arr) {
        return sum(arr) / (double) arr.length;
    }

    public static int min(int[] arr) {
        int m = arr[0];
        for (int i : arr) m = Math.min(m, i);
        return m;
    }

    public static int max(int[] arr) {
        int m = arr[0];
        for (int i : arr) m = Math.max(m, i);
        return m;
    }

    public static void main(String[] args) {
        int[] h = generateHeights(11);

        System.out.println("Mean = " + mean(h));
        System.out.println("Shortest = " + min(h));
        System.out.println("Tallest = " + max(h));
    }
}