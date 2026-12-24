package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode319 {
    public static int bulbSwitch(int n) {
        int low = 0;
        int high = n;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            if((long) mid * mid <= n) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return high;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = bulbSwitch(n);
        System.out.print(result);
    }
}
