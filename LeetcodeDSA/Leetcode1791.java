package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode1791 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total number: ");
        int n = sc.nextInt();
        int[][] edges = new int[n - 1][2];
        System.out.println("Enter edges in pair:");
        for (int i = 0; i < n - 1; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }
        System.out.println("Output: " + findCenter(edges));
    }
    public static int findCenter(int[][] edges) {
        int n = edges.length+1;
        int[] arr = new int[n+1];
        for(int i=0; i<edges.length; i++) {
            arr[edges[i][0]]++;
            arr[edges[i][1]]++;
        }
        for(int i=1; i<=n; i++) {
            if (arr[i] == n-1) {
                return i;
            }
        }
        return -1;
    }
}

//        method - 2

//    public static int findCenter(int[][] edges) {
//        if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
//            return edges[0][0];
//        } else {
//            return edges[0][1];
//        }
//    }
//}