
import java.util.Scanner;

public class Basic {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Employee Working Hours
        System.out.println("1. Employee Working Hours");

        System.out.print("Enter login hour: ");
        int loginHour = sc.nextInt();

        System.out.print("Enter login minutes: ");
        int loginMin = sc.nextInt();

        System.out.print("Enter logout hour: ");
        int logoutHour = sc.nextInt();

        System.out.print("Enter logout minutes: ");
        int logoutMin = sc.nextInt();

        int login = loginHour * 60 + loginMin;
        int logout = logoutHour * 60 + logoutMin;

        int totalMinutes = logout - login;

        System.out.println("Working Hours: " + totalMinutes / 60);
        System.out.println("Working Minutes: " + totalMinutes % 60);


        // 2. Fuel Cost
        System.out.println("\n2. Fuel Cost");

        System.out.print("Enter distance: ");
        double distance = sc.nextDouble();

        System.out.print("Enter mileage: ");
        double mileage = sc.nextDouble();

        System.out.print("Enter fuel price: ");
        double fuelPrice = sc.nextDouble();

        double fuelCost = (distance / mileage) * fuelPrice;

        System.out.println("Total Fuel Cost: " + fuelCost);


        // 3. Restaurant Bill Splitting
        System.out.println("\n3. Restaurant Bill");

        System.out.print("Enter total bill: ");
        double bill = sc.nextDouble();

        System.out.print("Enter number of people: ");
        int people = sc.nextInt();

        double share = bill / people;

        System.out.println("Each Person Should Pay: " + share);


        // 4. Total Seconds
        System.out.println("\n4. Total Seconds");

        System.out.print("Enter days: ");
        int days = sc.nextInt();

        System.out.print("Enter hours: ");
        int hours = sc.nextInt();

        System.out.print("Enter minutes: ");
        int minutes = sc.nextInt();

        int seconds = days * 24 * 60 * 60
                    + hours * 60 * 60
                    + minutes * 60;

        System.out.println("Total Seconds: " + seconds);


        // 5. Remaining Balance
        System.out.println("\n5. Remaining Balance");

        System.out.print("Enter available money: ");
        double money = sc.nextDouble();

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        double total = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter product " + i + " price: ");
            double price = sc.nextDouble();

            total = total + price;
        }

        double balance = money - total;

        System.out.println("Total Purchase: " + total);
        System.out.println("Remaining Balance: " + balance);


        // 6. Percentage Price Increase
        System.out.println("\n6. Percentage Increase");

        System.out.print("Enter old price: ");
        double oldPrice = sc.nextDouble();

        System.out.print("Enter new price: ");
        double newPrice = sc.nextDouble();

        double increase = newPrice - oldPrice;

        double percentage = (increase / oldPrice) * 100;

        System.out.println("Price Increase: " + percentage + "%");


        // 7. Data Consumption in GB
        System.out.println("\n7. Data Consumption");

        System.out.print("Enter MB: ");
        double mb = sc.nextDouble();

        System.out.print("Enter KB: ");
        double kb = sc.nextDouble();

        double gb = (mb / 1024) + (kb / (1024 * 1024));

        System.out.println("Total Data in GB: " + gb);


        // 8. Attendance Percentage
        System.out.println("\n8. Attendance Percentage");

        System.out.print("Enter classes attended: ");
        int attended = sc.nextInt();

        System.out.print("Enter classes conducted: ");
        int conducted = sc.nextInt();

        double attendance = (attended * 100.0) / conducted;

        System.out.println("Attendance Percentage: " + attendance + "%");


        // 9. Simple Interest and Bank Balance
        System.out.println("\n9. Bank Balance");

        System.out.print("Enter principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter annual interest rate: ");
        double rate = sc.nextDouble();

        System.out.print("Enter number of years: ");
        int years = sc.nextInt();

        double interest = (principal * rate * years) / 100;

        double finalBalance = principal + interest;

        System.out.println("Simple Interest: " + interest);
        System.out.println("Final Bank Balance: " + finalBalance);


        // 10. Minimum Number of Notes
        System.out.println("\n10. Currency Notes");

        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < notes.length; i++) {

            int count = amount / notes[i];

            if (count > 0) {
                System.out.println(notes[i] + " : " + count);
            }

            amount = amount % notes[i];
        }

        sc.close();
    }
}
