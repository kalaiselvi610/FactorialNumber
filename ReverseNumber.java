import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        int number, reverse = 0;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        number = sc.nextInt();

        while (number != 0) {
            int digit = number % 10;      // get last digit
            reverse = reverse * 10 + digit; // add digit to reverse
            number = number / 10;         // remove last digit
        }

        System.out.println("Reverse number is: " + reverse);
    }
}
