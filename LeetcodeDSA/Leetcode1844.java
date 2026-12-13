package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode1844 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string with numbers:");
        String str = sc.nextLine();

        System.out.println("Output: "+replaceDigits(str));
    }
    public static String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for(int i=1; i<arr.length; i+=2) {
            int ascii = (int) arr[i-1];
            int digit = Character.getNumericValue(arr[i]);

            arr[i] = (char) (ascii + digit);
        }
        return String.valueOf(arr);
    }
}
