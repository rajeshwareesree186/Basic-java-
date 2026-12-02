
public class PatternPrograms {

    public static void main(String[] args) {

        // 46. Continuous Numbers

        System.out.println("46. Number Pattern");

        int num = 1;

        for (int i = 1; i <= 15; i++) {
            System.out.print(num + " ");
            num++;
        }

        System.out.println("\n");


        // 47. Alphabet Pattern

        System.out.println("47. Alphabet Pattern");

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print((char)(64 + j));
            }

            System.out.println();
        }

        for (int i = 4; i >= 1; i--) {

            for (int j = 1; j <= i; j++) {
                System.out.print((char)(64 + j));
            }

            System.out.println();
        }


        // 48. Number Pyramid Pattern

        System.out.println("\n48. Number Pyramid");

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }

            for (int j = i; j <= 2 * i - 1; j++) {
                System.out.print(j);
            }

            for (int j = 2 * i - 2; j >= i; j--) {
                System.out.print(j);
            }

            System.out.println();
        }


        // 49. Star Pattern

        System.out.println("\n49. Star Pattern");

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.print("       ");

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }


        // 50. Binary Pattern

        System.out.println("\n50. Binary Pattern");

        for (int i = 1; i <= 6; i++) {

            for (int j = 1; j <= i; j++) {

                if (j % 2 == 1) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
            }

            System.out.print(" ");
        }

        System.out.println();

    }
}
