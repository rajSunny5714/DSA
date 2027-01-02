package LeetcodeDSA;

import java.util.Scanner;

public class Leetocode_1796 {
    public static int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(Character.isDigit(ch)) {
                int digit = ch-'0';
                if(digit>largest) {
                    secondLargest = largest;
                    largest = digit;
                } else if(digit<largest && digit>secondLargest) {
                    secondLargest = digit;
                }
            }
        }
        return secondLargest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String with digit:");
        String str = sc.nextLine();
        int result = secondHighest(str);
        System.out.println("Output: "+result);
    }
}