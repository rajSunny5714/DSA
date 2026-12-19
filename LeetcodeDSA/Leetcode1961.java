package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode1961 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int s = sc.nextInt();
        sc.nextLine();

        String[] word = new String[s];
        for(int i=0; i<word.length; i++) {
            System.out.print("Enter word "+(i+1)+": ");
            word[i] = sc.nextLine();
        }
        boolean res = isPrefixString(str, word);
        System.out.println("Output: "+res);
    }
    public static boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<words.length; i++) {
            sb.append(words[i]);
            if(sb.toString().equals(s)) {
                return true;
            }
            if(sb.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}


//iloveleetcode
//        4
//        i love leetcode apples


//iloveleetcode
//        4
//        apples i love leetcode