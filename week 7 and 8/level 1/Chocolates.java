import java.util.Scanner;

public class Chocolates {
    public static int[] distribute(int total, int children) {
        return new int[]{total / children, total % children};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int total = sc.nextInt();
        int children = sc.nextInt();

        int[] result = distribute(total, children);

        System.out.println("Each gets = " + result[0]);
        System.out.println("Remaining = " + result[1]);
    }
}