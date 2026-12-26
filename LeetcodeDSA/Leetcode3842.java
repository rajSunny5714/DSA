package LeetcodeDSA;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Leetcode3842 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        List<Integer> arr = new ArrayList<>();
        System.out.println("Enter the elements:");
        for(int i=0; i<n; i++) {
            arr.add(sc.nextInt());
        }
        List<Integer> result = toggleLightBulbs(arr);
        System.out.print("Output: "+result);
    }
    public static List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr = new boolean[101];
        for(int i=0; i<bulbs.size(); i++) {
            arr[bulbs.get(i)] = !arr[bulbs.get(i)];
        }
        List<Integer> ans = new ArrayList<>();
        for(int i=1; i<=100; i++) {
            if(arr[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}