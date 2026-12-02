
import java.util.Scanner;

public class LoopPrograms {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Multiplication Table in Descending Order
        System.out.println("1. Multiplication Table");

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        for (int i = 10; i >= 1; i--) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }


        // 2. Sum of Alternate Positions
        System.out.println("\n2. Sum of Alternate Positions");

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = 1; i <= n; i += 2) {
            sum = sum + i;
        }

        System.out.println("Sum: " + sum);


        // 3. Numbers Having Exactly Three Factors
        System.out.println("\n3. Numbers with Exactly Three Factors");

        System.out.print("Enter N: ");
        int limit = sc.nextInt();

        for (int i = 1; i <= limit; i++) {

            int count = 0;

            for (int j = 1; j <= i; j++) {

                if (i % j == 0) {
                    count++;
                }
            }

            if (count == 3) {
                System.out.println(i);
            }
        }


        // 4. Trailing Zeros in Factorial
        System.out.println("\n4. Trailing Zeros in Factorial");

        System.out.print("Enter a number: ");
        int fact = sc.nextInt();

        int zeros = 0;

        while (fact > 0) {
            fact = fact / 5;
            zeros = zeros + fact;
        }

        System.out.println("Trailing Zeros: " + zeros);


        // 5. Generate Series 2, 6, 12, 20...
        System.out.println("\n5. Generate Series");

        System.out.print("Enter number of terms: ");
        int terms = sc.nextInt();

        for (int i = 1; i <= terms; i++) {

            int value = i * (i + 1);

            System.out.print(value + " ");
        }

        System.out.println();


        // 6. Two Digit Numbers Without Repeating Digits
        System.out.println("\n6. Two Digit Numbers");

        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= 3; j++) {

                if (i != j) {
                    System.out.println(i * 10 + j);
                }
            }
        }


        // 7. Digital Root
        System.out.println("\n7. Digital Root");

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        number = Math.abs(number);

        while (number >= 10) {

            int digitSum = 0;

            while (number > 0) {
                digitSum = digitSum + number % 10;
                number = number / 10;
            }

            number = digitSum;
        }

        System.out.println("Digital Root: " + number);


        // 8. Sum of First N Square Numbers
        System.out.println("\n8. Sum of Square Series");

        System.out.print("Enter N: ");
        int count = sc.nextInt();

        int total = 0;

        for (int i = 1; i <= count; i++) {

            total = total + (i * i);
        }

        System.out.println("Sum: " + total);


        // 9. ATM PIN Verification
        System.out.println("\n9. ATM PIN Verification");

        int correctPin = 1234;
        int attempts = 0;
        boolean verified = false;

        while (attempts < 3) {

            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            if (pin == correctPin) {
                System.out.println("Correct PIN. Access Granted!");
                verified = true;
                break;
            }
            else {
                attempts++;
                System.out.println("Incorrect PIN");

                System.out.println("Attempts Left: " + (3 - attempts));
            }
        }

        if (verified == false) {
            System.out.println("ATM Blocked. Maximum Attempts Reached.");
        }


        // 10. Number in Words Digit by Digit
        System.out.println("\n10. Number in Words");

        System.out.print("Enter a number: ");
        long value = sc.nextLong();

        if (value == 0) {
            System.out.println("Zero");
        }
        else {

            if (value < 0) {
                System.out.print("Minus ");
                value = -value;
            }

            long reverse = 0;

            while (value > 0) {
                long digit = value % 10;
                reverse = reverse * 10 + digit;
                value = value / 10;
            }

            while (reverse > 0) {

                int digit = (int)(reverse % 10);

                switch (digit) {

                    case 0:
                        System.out.print("Zero ");
                        break;

                    case 1:
                        System.out.print("One ");
                        break;

                    case 2:
                        System.out.print("Two ");
                        break;

                    case 3:
                        System.out.print("Three ");
                        break;

                    case 4:
                        System.out.print("Four ");
                        break;

                    case 5:
                        System.out.print("Five ");
                        break;

                    case 6:
                        System.out.print("Six ");
                        break;

                    case 7:
                        System.out.print("Seven ");
                        break;

                    case 8:
                        System.out.print("Eight ");
                        break;

                    case 9:
                        System.out.print("Nine ");
                        break;
                }

                reverse = reverse / 10;
            }
        }

        sc.close();
    }
}
