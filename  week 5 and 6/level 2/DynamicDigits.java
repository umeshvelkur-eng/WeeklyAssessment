import java.util.Scanner;

public class DynamicDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int max = 10;
        int[] digits = new int[max];
        int index = 0;

        while (num != 0) {
            if (index == max) {
                max += 10;
                int[] temp = new int[max];

                for (int i = 0; i < digits.length; i++)
                    temp[i] = digits[i];

                digits = temp;
            }

            digits[index++] = num % 10;
            num /= 10;
        }

        System.out.println("Digits stored successfully!");
    }
}