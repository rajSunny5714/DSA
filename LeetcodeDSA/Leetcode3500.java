package LeetcodeDSA;

import java.util.Scanner;
import java.util.Arrays;

public class Leetcode3500 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please note both array have the same size:");
        System.out.println("Enter the size of the array:");
        int s = sc.nextInt();

        int[] arr1 = new int[s];
        System.out.println("Enter the elements of the 1st array:");
        for(int i=0; i<s; i++) {
            arr1[i] = sc.nextInt();
        }
        int[] arr2 = new int[s];
        System.out.println("Enter the elements of the 2nd array:");
        for(int j=0; j<s; j++) {
            arr2[j] = sc.nextInt();
        }
        System.out.println("Enter the value of K:");
        int k = sc.nextInt();

        int res = (int) minimumCost(arr1, arr2, k);
        System.out.println("Output: "+res);
    }
    public static long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n+1];
        long[] prefixCost = new long[n+1];
        for(int i=0; i<n; i++) {
            prefixNums[i+1] = prefixNums[i] + nums[i];
            prefixCost[i+1] = prefixCost[i] + cost[i];
        }
        long[] dp = new long[n+1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        for(int i=1; i<=n; i++) {
            for(int j=0; j<i; j++) {
                long segmentCost = prefixCost[i] - prefixCost[j];
                long current = dp[j] + prefixNums[i] * segmentCost;
                if(j > 0) {
                    current += (long) k * (prefixCost[n] - prefixCost[j]);
                }
                dp[i] = Math.min(dp[i], current);
            }
        }
        return dp[n] + (long) k * prefixCost[n];
    }
}