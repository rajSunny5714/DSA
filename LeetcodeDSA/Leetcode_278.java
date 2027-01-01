package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode_278 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        System.out.print("Enter the bad value: ");
        int badVersion = sc.nextInt();
        int result = firstBadVersion(n, badVersion);
        System.out.print("Output: "+result);
    }
    public static int firstBadVersion(int n, int badVersion) {
        int low = 1;
        int high = n;
        while (low < high) {
            int mid = low+(high-low)/2;
            if(isBadVersion(mid, badVersion)) {
                high = mid;
            } else {
                low = mid+1;
            }
        }
        return low;
    }
    public static boolean isBadVersion(int mid, int badVersion) {
        return mid >= badVersion;
    }
}
