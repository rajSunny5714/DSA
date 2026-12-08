package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode2256 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int s = sc.nextInt();
        int[] arr = new int[s];
        System.out.println("Enter the elements of the array:");
        for(int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Output: "+minimumAverageDifference(arr));
    }
    public static int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;
        for(int num : nums) {
            totalSum += num;
        }
        for(int i=0; i<nums.length; i++) {
            prefixSum += nums[i];
            long leftAvg = prefixSum / (i+1);
            long rightAvg = 0;
            if(i < nums.length - 1) {
                rightAvg = (totalSum - prefixSum) / (nums.length - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if(diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}
