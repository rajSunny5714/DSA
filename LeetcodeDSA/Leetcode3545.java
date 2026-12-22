package LeetcodeDSA;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Leetcode3545 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String str = sc.nextLine();

        System.out.println("Enter the value of the K:");
        int k = sc.nextInt();

        int result = minDeletion(str, k);
        System.out.println("Output: "+result);
    }
    public static int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i=0; i<s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<26; i++) {
            if(freq[i] > 0) {
                list.add(freq[i]);
            }
        }
        Collections.sort(list);
        int del = 0;
        while(list.size() > k) {
            del += list.get(0);
            list.remove(0);
        }
        return del;
    }
}
