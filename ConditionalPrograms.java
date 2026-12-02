
import java.util.Scanner;

public class ConditionalPrograms {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Valid Date
        System.out.println("1. Valid Date");

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        int maxDays = 0;

        if (month >= 1 && month <= 12) {

            if (month == 2) {
                if ((year % 400 == 0) ||
                    (year % 4 == 0 && year % 100 != 0)) {
                    maxDays = 29;
                } else {
                    maxDays = 28;
                }
            }
            else if (month == 4 || month == 6 ||
                     month == 9 || month == 11) {
                maxDays = 30;
            }
            else {
                maxDays = 31;
            }
        }

        if (day >= 1 && day <= maxDays && year > 0) {
            System.out.println("Valid Date");
        } else {
            System.out.println("Invalid Date");
        }


        // 2. Divisible by 3 or 7
        System.out.println("\n2. Divisibility Check");

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        if (num % 3 == 0 && num % 7 == 0) {
            System.out.println("Divisible by both 3 and 7");
        }
        else if (num % 3 == 0) {
            System.out.println("Divisible by 3 only");
        }
        else if (num % 7 == 0) {
            System.out.println("Divisible by 7 only");
        }
        else {
            System.out.println("Not divisible by 3 or 7");
        }


        // 3. Shipping Charge
        System.out.println("\n3. Shipping Charge");

        System.out.print("Enter parcel weight in kg: ");
        double weight = sc.nextDouble();

        int shipping;

        if (weight <= 1 && weight > 0) {
            shipping = 50;
        }
        else if (weight <= 5 && weight > 1) {
            shipping = 100;
        }
        else if (weight <= 10 && weight > 5) {
            shipping = 200;
        }
        else if (weight > 10) {
            shipping = 300;
        }
        else {
            shipping = 0;
        }

        if (weight > 0) {
            System.out.println("Shipping Charge: " + shipping);
        } else {
            System.out.println("Invalid Weight");
        }


        // 4. Voting and Election Eligibility
        System.out.println("\n4. Election Eligibility");

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("Eligible to Vote");
        } else {
            System.out.println("Not Eligible to Vote");
        }

        if (age >= 25) {
            System.out.println("Eligible to Contest Election");
        } else {
            System.out.println("Not Eligible to Contest Election");
        }


        // 5. Mobile Recharge with Tax
        System.out.println("\n5. Mobile Recharge");

        System.out.println("1. Plan - 199");
        System.out.println("2. Plan - 299");
        System.out.println("3. Plan - 399");

        System.out.print("Select plan: ");
        int choice = sc.nextInt();

        double recharge = 0;

        switch (choice) {
            case 1:
                recharge = 199;
                break;

            case 2:
                recharge = 299;
                break;

            case 3:
                recharge = 399;
                break;

            default:
                System.out.println("Invalid Plan");
        }

        if (recharge > 0) {
            double tax = recharge * 18 / 100;
            double finalAmount = recharge + tax;

            System.out.println("Plan Amount: " + recharge);
            System.out.println("Tax: " + tax);
            System.out.println("Final Recharge: " + finalAmount);
        }


        // 6. Quadratic Equation Roots
        System.out.println("\n6. Quadratic Roots");

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a Quadratic Equation");
        } else {
            double d = b * b - 4 * a * c;

            if (d > 0) {
                System.out.println("Two Distinct Real Roots");
            }
            else if (d == 0) {
                System.out.println("Two Equal Real Roots");
            }
            else {
                System.out.println("Complex Roots");
            }
        }


        // 7. Valid Time in 24-Hour Format
        System.out.println("\n7. Valid Time");

        System.out.print("Enter hour: ");
        int h = sc.nextInt();

        System.out.print("Enter minutes: ");
        int m = sc.nextInt();

        if (h >= 0 && h <= 23 && m >= 0 && m <= 59) {
            System.out.println("Valid Time");
        } else {
            System.out.println("Invalid Time");
        }


        // 8. Triangle Type
        System.out.println("\n8. Triangle Type");

        System.out.print("Enter first angle: ");
        int x = sc.nextInt();

        System.out.print("Enter second angle: ");
        int y = sc.nextInt();

        System.out.print("Enter third angle: ");
        int z = sc.nextInt();

        if (x > 0 && y > 0 && z > 0 &&
            x + y + z == 180) {

            System.out.println("Valid Triangle");

            if (x == 60 && y == 60 && z == 60) {
                System.out.println("Equiangular Triangle");
            }
            else if (x == 90 || y == 90 || z == 90) {
                System.out.println("Right-Angled Triangle");
            }
            else if (x > 90 || y > 90 || z > 90) {
                System.out.println("Obtuse-Angled Triangle");
            }
            else {
                System.out.println("Acute-Angled Triangle");
            }

        } else {
            System.out.println("Invalid Triangle");
        }


        // 9. Employee Overtime Payment
        System.out.println("\n9. Overtime Payment");

        System.out.print("Enter hours worked: ");
        int worked = sc.nextInt();

        System.out.print("Enter overtime payment per hour: ");
        double overtimeRate = sc.nextDouble();

        if (worked > 40) {
            double overtimeHours = worked - 40;
            double payment = overtimeHours * overtimeRate;

            System.out.println("Overtime Hours: " + overtimeHours);
            System.out.println("Overtime Payment: " + payment);
        } else {
            System.out.println("No Overtime Payment");
        }


        // 10. Multiple of Exactly One of 4 and 6
        System.out.println("\n10. Multiple of Exactly One");

        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if ((number % 4 == 0 && number % 6 != 0) ||
            (number % 4 != 0 && number % 6 == 0)) {

            System.out.println("Multiple of Exactly One");
        }
        else {
            System.out.println("Not a Multiple of Exactly One");
        }

        sc.close();
    }
}
