import java.util.Scanner;

public class Division {
    public static int[] find(int n, int d) {
        return new int[]{n / d, n % d};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int d = sc.nextInt();

        int[] result = find(n, d);

        System.out.println("Quotient = " + result[0]);
        System.out.println("Remainder = " + result[1]);
    }
}