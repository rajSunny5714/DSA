package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode3738 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
        }
        int res = longestSubarray(arr);
        System.out.println("Output: "+res);
    }
    public static int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        for(int i = 0; i < n; i++) {
            left[i] = 1;
            if(i > 0 && nums[i] >= nums[i-1]) {
                left[i] = left[i-1] + 1;
            }
        }
        for(int i = n-1; i >= 0; i--) {
            right[i] = 1;
            if(i < n-1 && nums[i] <= nums[i+1]) {
                right[i] = right[i+1] + 1;
            }
        }
        int ans = 1;
        for(int i = 0; i < n; i++) {
            int l = i>0 ? left[i-1] : 0;
            int r = i < n-1 ? right[i+1] : 0;

            ans = Math.max(ans, Math.max(l, r) + 1);
            if(i > 0 && i < n - 1 && nums[i-1] <= nums[i+1]) {
                ans = Math.max(ans, l + r + 1);
            }
        }
        return ans;
    }
}
