public class RandomStats {

    public static int[] generate(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = 1000 + (int)(Math.random() * 9000);
        }
        return arr;
    }

    public static double[] stats(int[] arr) {
        int min = arr[0], max = arr[0], sum = 0;

        for (int i : arr) {
            sum += i;
            min = Math.min(min, i);
            max = Math.max(max, i);
        }

        return new double[]{sum / (double)arr.length, min, max};
    }

    public static void main(String[] args) {
        int[] arr = generate(5);
        double[] result = stats(arr);

        System.out.println("Average = " + result[0]);
        System.out.println("Min = " + result[1]);
        System.out.println("Max = " + result[2]);
    }
}