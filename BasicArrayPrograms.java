
import java.util.*;

public class BasicArrayPrograms {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Longest Consecutive Increasing Sequence
        int[] a1 = {1, 2, 3, 2, 3, 4, 5, 1};

        int count = 1, max = 1;

        for (int i = 1; i < a1.length; i++) {
            if (a1[i] > a1[i - 1]) {
                count++;
            } else {
                count = 1;
            }

            if (count > max) {
                max = count;
            }
        }

        System.out.println("1. Longest Increasing Sequence Length: " + max);


        // 2. Element Occurring Odd Number of Times
        int[] a2 = {2, 3, 2, 4, 3, 4, 5};

        int odd = 0;

        for (int i = 0; i < a2.length; i++) {
            odd = odd ^ a2[i];
        }

        System.out.println("2. Odd Occurring Element: " + odd);


        // 3. Alternating Positive and Negative
        int[] a3 = {1, 2, -3, -4, 5, -6};

        int[] positive = new int[a3.length];
        int[] negative = new int[a3.length];

        int p = 0, n = 0;

        for (int x : a3) {
            if (x >= 0) {
                positive[p++] = x;
            } else {
                negative[n++] = x;
            }
        }

        int i = 0, j = 0, k = 0;

        while (i < p && j < n) {
            a3[k++] = positive[i++];
            a3[k++] = negative[j++];
        }

        while (i < p) {
            a3[k++] = positive[i++];
        }

        while (j < n) {
            a3[k++] = negative[j++];
        }

        System.out.print("3. Alternating Array: ");
        System.out.println(Arrays.toString(a3));


        // 4. Equilibrium Index
        int[] a4 = {1, 3, 5, 2, 2};

        int total = 0, left = 0;

        for (int x : a4) {
            total += x;
        }

        System.out.print("4. Equilibrium Index: ");

        boolean found = false;

        for (i = 0; i < a4.length; i++) {
            total -= a4[i];

            if (left == total) {
                System.out.print(i + " ");
                found = true;
            }

            left += a4[i];
        }

        if (!found) {
            System.out.print("Not Found");
        }

        System.out.println();


        // 5. Leaders in an Array
        int[] a5 = {16, 17, 4, 3, 5, 2};

        System.out.print("5. Leaders: ");

        int leader = a5[a5.length - 1];

        System.out.print(leader + " ");

        for (i = a5.length - 2; i >= 0; i--) {
            if (a5[i] > leader) {
                leader = a5[i];
                System.out.print(leader + " ");
            }
        }

        System.out.println();


        // 6. Majority Element
        int[] a6 = {2, 2, 1, 2, 3, 2, 2};

        int candidate = 0, votes = 0;

        for (int x : a6) {
            if (votes == 0) {
                candidate = x;
            }

            if (x == candidate) {
                votes++;
            } else {
                votes--;
            }
        }

        int frequency = 0;

        for (int x : a6) {
            if (x == candidate) {
                frequency++;
            }
        }

        if (frequency > a6.length / 2) {
            System.out.println("6. Majority Element: " + candidate);
        } else {
            System.out.println("6. Majority Element: Not Found");
        }


        // 7. Smallest Missing Positive Integer
        int[] a7 = {3, 4, -1, 1};

        int missing = 1;

        while (true) {
            boolean exists = false;

            for (int x : a7) {
                if (x == missing) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                break;
            }

            missing++;
        }

        System.out.println("7. Smallest Missing Positive: " + missing);


        // 8. Even Index Smaller Than Odd Index
        int[] a8 = {3, 1, 2, 4, 5, 6};

        Arrays.sort(a8);

        for (i = 0; i < a8.length - 1; i += 2) {
            int temp = a8[i];
            a8[i] = a8[i + 1];
            a8[i + 1] = temp;
        }

        System.out.println("8. Rearranged Array: " + Arrays.toString(a8));


        // 9. Maximum Sum Contiguous Subarray
        int[] a9 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int currentSum = a9[0];
        int maxSum = a9[0];

        for (i = 1; i < a9.length; i++) {
            currentSum = Math.max(a9[i], currentSum + a9[i]);

            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("9. Maximum Subarray Sum: " + maxSum);


        // 10. Longest Subarray With Given Target Sum
        int[] a10 = {1, 2, 3, 1, 1, 1, 1, 2};
        
        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        int sum = 0, longest = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        for (i = 0; i < a10.length; i++) {
            sum += a10[i];

            if (map.containsKey(sum - target)) {
                int length = i - map.get(sum - target);
                longest = Math.max(longest, length);
            }

            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        System.out.println("10. Longest Subarray Length: " + longest);

        sc.close();
    }
}
