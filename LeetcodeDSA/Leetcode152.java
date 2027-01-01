package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode152 {
    public static int maxProduct(int[] nums) {
        int max = nums[0];
        int min = nums[0];
        int ans = nums[0];
        for(int i=1; i<nums.length; i++) {
            int temp = Math.max(nums[i], Math.max(nums[i] * max, nums[i] * min));
            min = Math.min(nums[i], Math.min(nums[i] * max, nums[i] * min));
            max = temp;
            ans = Math.max(ans, max);
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for(int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int result = maxProduct(arr);
        System.out.println("Output: "+result);
    }
}
