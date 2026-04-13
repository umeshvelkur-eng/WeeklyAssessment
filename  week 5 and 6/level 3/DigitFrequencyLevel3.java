import java.util.Scanner;

public class DigitFrequencyLevel3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Input number
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num;
        int count = 0;

        // Step 2: Count digits
        while (temp != 0) {
            count++;
            temp /= 10;
        }

        // Step 3: Store digits in array
        int[] digits = new int[count];
        temp = num;
        int index = 0;

        while (temp != 0) {
            digits[index++] = temp % 10;
            temp /= 10;
        }

        // Step 4: Frequency array
        int[] freq = new int[10];

        // Step 5: Count frequency
        for (int i = 0; i < digits.length; i++) {
            freq[digits[i]]++;
        }

        // Step 6: Display result
        System.out.println("Digit Frequencies:");
        for (int i = 0; i < 10; i++) {
            if (freq[i] > 0) {
                System.out.println(i + " occurs " + freq[i] + " times");
            }
        }
    }
}