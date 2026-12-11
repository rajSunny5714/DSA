package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode3983 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any string:");
        String s = sc.nextLine();
        System.out.println("Enter any other string:");
        String t = sc.nextLine();
        System.out.println("Output: "+canMakeSubsequence(s,t));
    }
    public static boolean canMakeSubsequence(String s, String t) {
        String[] melvoritha = {s, t};
        int n = s.length(), m = t.length();
        int[] pre = new int[n + 1];
        pre[0] = -1;
        int j = 0;
        for(int i=0; i<n; i++) {
            while(j<m && t.charAt(j)!= s.charAt(i))
                j++;
            if(j==m) {
                for(int k=i+1; k<=n; k++)
                    pre[k] = m;
                break;
            }
            pre[i+1] = j++;
        }
        if(pre[n] != m) {
            return true;
        }
        int[] suf = new int[n+1];
        suf[n] = m;
        j = m-1;
        for(int i=n-1; i>=0; i--) {
            while(j >= 0 && t.charAt(j) != s.charAt(i))
                j--;
            if(j < 0) {
                for(int k=i; k>=0; k--)
                    suf[k] = -1;
                break;
            }
            suf[i] = j--;
        }
        for(int i=0; i<n; i++) {
            int l = pre[i];
            int r = suf[i+1];
            if(l==m || r == -1) {
                continue;
            }
            if(r-l > 1) {
                return true;
            }
        }
        return false;
    }
}