package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode3964 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for(int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
        }
        int result = minLights(arr);
        System.out.println("Output: "+result);
    }
    public static int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        boolean[] arr = new boolean[n];
        for(int i=0; i<n; i++) {
            if(lights[i] > 0) {
                int l = Math.max(0, i-lights[i]);
                int r = Math.min(n-1, i+lights[i]);

                diff[l]++;
                diff[r+1]--;
            }
        }
        int cover = 0;
        for(int i=0; i<n; i++) {
            cover += diff[i];
            arr[i] = cover > 0;
        }
        int cnt = 0;
        int i = 0;
        while(i < n) {
            if(arr[i]) {
                i++;
            } else {
                cnt++;
                int p = Math.min(n-1, i+1);
                int r = Math.min(n-1, p+1);
                i = r + 1;
            }
        }
        return cnt;
    }
}
