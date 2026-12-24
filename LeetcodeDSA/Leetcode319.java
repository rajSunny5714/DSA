package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode319 {

    // method - 1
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

    // method -2

//    public static int bulbSwitch(int n) {
//
//        return (int) Math.sqrt(n);
//    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int result = bulbSwitch(n);
        System.out.print("Output: "+result);
    }
}
