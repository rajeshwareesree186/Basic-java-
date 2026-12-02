
import java.util.Scanner;

public class SpecialNumbers {

    // Prime Number Method
    static boolean isPrime(long n) {

        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    // Sum of Digits Method
    static int digitSum(long n) {

        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n = n / 10;
        }

        return sum;
    }

    // Palindrome Method
    static boolean isPalindrome(long n) {

        long temp = n;
        long reverse = 0;

        while (temp > 0) {
            long digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }

        return n == reverse;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        // 1. Kaprekar Number
        System.out.println("1. Kaprekar Number");

        System.out.print("Enter number: ");
        long num = sc.nextLong();

        long square = num * num;
        long temp = num;
        long divisor = 10;

        while (temp >= 10) {
            divisor = divisor * 10;
            temp = temp / 10;
        }

        long left = square / divisor;
        long right = square % divisor;

        if (num > 0 && left + right == num) {
            System.out.println("Kaprekar Number");
        } else {
            System.out.println("Not a Kaprekar Number");
        }


        // 2. Smith Number
        System.out.println("\n2. Smith Number");

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int original = n;
        int factorSum = 0;

        for (int i = 2; i <= n / i; i++) {

            while (n % i == 0) {
                factorSum += digitSum(i);
                n = n / i;
            }
        }

        if (n > 1) {
            factorSum += digitSum(n);
        }

        if (original > 1 && !isPrime(original) &&
            digitSum(original) == factorSum) {

            System.out.println("Smith Number");
        } else {
            System.out.println("Not a Smith Number");
        }


        // 3. Disarium Number
        System.out.println("\n3. Disarium Number");

        System.out.print("Enter number: ");
        int number = sc.nextInt();

        int count = 0;
        int t = number;

        while (t > 0) {
            count++;
            t = t / 10;
        }

        int sum = 0;
        t = number;
        int position = count;

        while (t > 0) {

            int digit = t % 10;
            int power = 1;

            for (int i = 1; i <= position; i++) {
                power = power * digit;
            }

            sum = sum + power;
            position--;
            t = t / 10;
        }

        if (number > 0 && sum == number) {
            System.out.println("Disarium Number");
        } else {
            System.out.println("Not a Disarium Number");
        }


        // 4. Keith Number
        System.out.println("\n4. Keith Number");

        System.out.print("Enter number: ");
        int keith = sc.nextInt();

        int digits = 0;
        int tempNum = keith;

        while (tempNum > 0) {
            digits++;
            tempNum = tempNum / 10;
        }

        int[] arr = new int[digits];

        tempNum = keith;

        for (int i = digits - 1; i >= 0; i--) {
            arr[i] = tempNum % 10;
            tempNum = tempNum / 10;
        }

        int next = 0;
        boolean found = false;

        if (keith >= 10) {

            while (next < keith) {

                next = 0;

                for (int i = 0; i < digits; i++) {
                    next = next + arr[i];
                }

                for (int i = 0; i < digits - 1; i++) {
                    arr[i] = arr[i + 1];
                }

                arr[digits - 1] = next;

                if (next == keith) {
                    found = true;
                    break;
                }
            }
        }

        if (found) {
            System.out.println("Keith Number");
        } else {
            System.out.println("Not a Keith Number");
        }


        // 5. Pronic Number
        System.out.println("\n5. Pronic Number");

        System.out.print("Enter number: ");
        int pronic = sc.nextInt();

        boolean isPronic = false;

        for (int i = 0; (long) i * (i + 1) <= pronic; i++) {

            if (i * (i + 1) == pronic) {
                isPronic = true;
                break;
            }
        }

        if (pronic >= 0 && isPronic) {
            System.out.println("Pronic Number");
        } else {
            System.out.println("Not a Pronic Number");
        }


        // 6. Largest Prime Digit
        System.out.println("\n6. Largest Prime Digit");

        System.out.print("Enter number: ");
        int largest = sc.nextInt();

        int max = -1;

        while (largest > 0) {

            int digit = largest % 10;

            if ((digit == 2 || digit == 3 ||
                 digit == 5 || digit == 7) && digit > max) {

                max = digit;
            }

            largest = largest / 10;
        }

        if (max != -1) {
            System.out.println("Largest Prime Digit: " + max);
        } else {
            System.out.println("No Prime Digit Found");
        }


        // 7. Sum of Prime Factors
        System.out.println("\n7. Sum of Prime Factors");

        System.out.print("Enter number: ");
        int factor = sc.nextInt();

        int primeSum = 0;

        for (int i = 2; i <= factor / i; i++) {

            while (factor % i == 0) {
                primeSum = primeSum + i;
                factor = factor / i;
            }
        }

        if (factor > 1) {
            primeSum = primeSum + factor;
        }

        System.out.println("Sum of Prime Factors: " + primeSum);


        // 8. Circular Prime Number
        System.out.println("\n8. Circular Prime Number");

        System.out.print("Enter number: ");
        int circular = sc.nextInt();

        int tempCircular = circular;
        int divisorCircular = 1;
        int digitCount = 0;

        while (tempCircular > 0) {
            digitCount++;
            tempCircular = tempCircular / 10;
        }

        for (int i = 1; i < digitCount; i++) {
            divisorCircular = divisorCircular * 10;
        }

        boolean circularPrime = circular > 0;
        tempCircular = circular;

        for (int i = 0; i < digitCount && circularPrime; i++) {

            if (!isPrime(tempCircular)) {
                circularPrime = false;
                break;
            }

            int last = tempCircular % 10;

            tempCircular = (last * divisorCircular)
                         + (tempCircular / 10);
        }

        if (circularPrime) {
            System.out.println("Circular Prime Number");
        } else {
            System.out.println("Not a Circular Prime Number");
        }


        // 9. All Pairs of Factors
        System.out.println("\n9. Factor Pairs");

        System.out.print("Enter number: ");
        int value = sc.nextInt();

        if (value > 0) {

            for (int i = 1; i <= value / i; i++) {

                if (value % i == 0) {

                    int j = value / i;

                    System.out.println(i + " x " + j);
                }
            }

        } else {
            System.out.println("Enter a positive number");
        }


        // 10. Next Palindrome Number
        System.out.println("\n10. Next Palindrome Number");

        System.out.print("Enter number: ");
        long palindrome = sc.nextLong();

        long nextPalindrome = palindrome + 1;

        while (nextPalindrome > 0 &&
               !isPalindrome(nextPalindrome)) {

            nextPalindrome++;
        }

        if (nextPalindrome > 0) {
            System.out.println("Next Palindrome: " + nextPalindrome);
        } else {
            System.out.println("No Next Palindrome Found");
        }

        sc.close();
    }
}
