package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode2060 {
    static Boolean[][][] dp = new Boolean[41][41][2001];
    public static boolean possiblyEquals(String s1, String s2) {
        dp = new Boolean[41][41][2001];
        return solve(s1, s2, 0, 0, 0);
    }
    private static boolean solve(String s1, String s2, int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }
        int offset = 1000;
        if(dp[i][j][diff + offset] != null) {
            return dp[i][j][diff + offset];
        }
        boolean ans = false;
        if(i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for(int k = i; k<s1.length() && k<i+3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + s1.charAt(k) - '0';

                if(solve(s1, s2, k+1, j, diff+num)) {
                    ans = true;
                    break;
                }
            }
        } else if(j<s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for(int k=j; k < s2.length() && k<j+3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + s2.charAt(k) - '0';
                if(solve(s1, s2, i, k+1, diff-num)) {
                    ans = true;
                    break;
                }
            }
        } else if(diff > 0) {
            if(j < s2.length()) {
                ans = solve(s1, s2, i, j+1, diff-1);
            }
        } else if(diff < 0) {
            if(i < s1.length()) {
                ans = solve(s1, s2, i+1, j, diff+1);
            }
        } else {
            if(i<s1.length() && j<s2.length() && s1.charAt(i) == s2.charAt(j)) {
                ans = solve(s1, s2, i+1, j+1, 0);
            }
        }
        dp[i][j][diff + offset] = ans;
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 1st string:");
        String str1 = sc.nextLine();

        System.out.println("Enter 2nd String:");
        String str2 = sc.nextLine();

        boolean res = possiblyEquals(str1, str2);
        System.out.print("Output: "+res);
    }
}