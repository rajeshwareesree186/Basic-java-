
import java.util.Scanner;

public class Switch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Menu Driven Area Calculator
        System.out.println("1. Area Calculator");

        System.out.println("1. Square");
        System.out.println("2. Circle");
        System.out.println("3. Rectangle");
        System.out.println("4. Trapezium");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        double area = 0;

        switch (choice) {

            case 1:
                System.out.print("Enter side: ");
                double side = sc.nextDouble();

                area = side * side;
                System.out.println("Area of Square: " + area);
                break;

            case 2:
                System.out.print("Enter radius: ");
                double radius = sc.nextDouble();

                area = 3.14 * radius * radius;
                System.out.println("Area of Circle: " + area);
                break;

            case 3:
                System.out.print("Enter length: ");
                double length = sc.nextDouble();

                System.out.print("Enter breadth: ");
                double breadth = sc.nextDouble();

                area = length * breadth;
                System.out.println("Area of Rectangle: " + area);
                break;

            case 4:
                System.out.print("Enter first parallel side: ");
                double a = sc.nextDouble();

                System.out.print("Enter second parallel side: ");
                double b = sc.nextDouble();

                System.out.print("Enter height: ");
                double height = sc.nextDouble();

                area = 0.5 * (a + b) * height;
                System.out.println("Area of Trapezium: " + area);
                break;

            default:
                System.out.println("Invalid Choice");
        }


        // 2. Traffic Signal
        System.out.println("\n2. Traffic Signal");

        System.out.print("Enter signal color: ");
        String signal = sc.next().toUpperCase();

        switch (signal) {

            case "RED":
                System.out.println("STOP");
                break;

            case "YELLOW":
                System.out.println("WAIT");
                break;

            case "GREEN":
                System.out.println("GO");
                break;

            default:
                System.out.println("Invalid Signal");
        }


        // 3. Student Result System
        System.out.println("\n3. Student Result System");

        System.out.print("Enter marks in subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter marks in subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter marks in subject 3: ");
        int m3 = sc.nextInt();

        int total = m1 + m2 + m3;
        double average = total / 3.0;

        System.out.println("1. Total Marks");
        System.out.println("2. Average");
        System.out.println("3. Grade");

        System.out.print("Enter your choice: ");
        int option = sc.nextInt();

        switch (option) {

            case 1:
                System.out.println("Total Marks: " + total);
                break;

            case 2:
                System.out.println("Average: " + average);
                break;

            case 3:
                if (m1 < 35 || m2 < 35 || m3 < 35) {
                    System.out.println("Grade: F");
                }
                else if (average >= 90) {
                    System.out.println("Grade: A");
                }
                else if (average >= 75) {
                    System.out.println("Grade: B");
                }
                else if (average >= 60) {
                    System.out.println("Grade: C");
                }
                else {
                    System.out.println("Grade: D");
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }


        // 4. Food Ordering System
        System.out.println("\n4. Food Ordering System");

        System.out.println("1. Pizza - Rs.200");
        System.out.println("2. Burger - Rs.100");
        System.out.println("3. Sandwich - Rs.80");
        System.out.println("4. Biryani - Rs.180");

        System.out.print("Select food item: ");
        int food = sc.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        int price = 0;

        switch (food) {

            case 1:
                price = 200;
                break;

            case 2:
                price = 100;
                break;

            case 3:
                price = 80;
                break;

            case 4:
                price = 180;
                break;

            default:
                System.out.println("Invalid Food Choice");
        }

        if (price > 0 && quantity > 0) {
            int bill = price * quantity;

            System.out.println("Price: " + price);
            System.out.println("Quantity: " + quantity);
            System.out.println("Total Bill: " + bill);
        }
        else {
            System.out.println("Invalid Order");
        }


        // 5. Day Number to Weekday
        System.out.println("\n5. Weekday");

        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();

        switch (day) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid Day Number");
        }

        sc.close();
    }
}
