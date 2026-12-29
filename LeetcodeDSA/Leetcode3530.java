package LeetcodeDSA;

import java.util.Arrays;
import java.util.Scanner;

public class Leetcode3530 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of nodes (edges and score): ");
        int n = sc.nextInt();
        System.out.print("Enter number of edges: ");
        int m = sc.nextInt();

        int[][] edges = new int[m][2];

        System.out.println("Enter edges:");
        for (int i = 0; i < m; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }

        int[] score = new int[n];
        System.out.println("Enter score:");
        for (int i = 0; i < n; i++) {
            score[i] = sc.nextInt();
        }
        System.out.println("Maximum Profit: "+maxProfit(n, edges, score));
    }
    public static int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            pre[v] |= (1 << u);
        }
        int total = 1 << n;
        long[] dp = new long[total];
        Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;
        for(int mask=0; mask<total; mask++) {
            if(dp[mask] == Long.MIN_VALUE) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            for(int i=0; i<n; i++) {
                if((mask & (1 << i)) == 0 &&
                        (mask & pre[i]) == pre[i]) {
                    int newMask = mask | (1 << i);
                    long profit = dp[mask] + (long) score[i] * pos;
                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }
        return (int) dp[total-1];
    }
}