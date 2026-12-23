package LeetcodeDSA;

import java.util.Arrays;
import java.util.Scanner;

public class Leetcode2262 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any String: ");
        String str = sc.nextLine();

        long res = appealSum(str);
        System.out.print("Output: "+res);
    }
    public static long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        long total = 0;
        long sum = 0;
        Arrays.fill(last, -1);
        for(int i=0; i<n; i++) {
            int ch = s.charAt(i) - 'a';
            sum += i - last[ch];
            total += sum;
            last[ch] = i;
        }
        return total;
    }
}