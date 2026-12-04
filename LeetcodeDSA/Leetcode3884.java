package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode3884 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Character: ");
        String s = sc.nextLine();
        System.out.print("Output: "+firstMatchingIndex(s));
    }
    public static int firstMatchingIndex(String s) {
        int n = s.length();
        for(int i=0; i<n; i++) {
            if(s.charAt(i) == s.charAt(n-i-1)) {
                return i;
            }
        }
        return -1;
    }
}
