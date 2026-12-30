package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode2053 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the string: ");
        int n = sc.nextInt();
        String[] str = new String[n];
        System.out.println("Enter string elements:");
        for(int i=0; i<n; i++) {
            str[i] = sc.next();
        }
        System.out.print("Enter the target value: ");
        int t = sc.nextInt();
        String result = kthDistinct(str, t);
        System.out.println("Output: "+result);
    }
    public static String kthDistinct(String[] arr, int k) {
        for(int i=0; i<arr.length; i++) {
            boolean distinct = true;
            for(int j=0; j<arr.length; j++) {
                if(i!=j && arr[i].equals(arr[j])) {
                    distinct = false;
                    break;
                }
            }
            if(distinct) {
                k--;
                if(k==0) {
                    return arr[i];
                }
            }
        }
        return "";
    }

}
