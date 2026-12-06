package LeetcodeDSA;

import java.util.*;

public class Leetcode2097 {
    static Map<Integer, Stack<Integer>> graph = new HashMap<>();
    static List<int[]> res = new ArrayList<>();
    public static int[][] validArrangement(int[][] pairs) {
        graph.clear();
        res.clear();
        Map<Integer, Integer> dg = new HashMap<>();
        for(int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);
            dg.put(u, dg.getOrDefault(u, 0) + 1);
            dg.put(v, dg.getOrDefault(v, 0) - 1);
        }
        int start = pairs[0][0];
        for(int node : dg.keySet()) {
            if(dg.get(node) == 1) {
                start = node;
                break;
            }
        }
        System.out.println("\nStarting Node: "+start);

        dfs(start);
        int[][] ans = new int[res.size()][2];
        for(int i=0; i<res.size(); i++) {
            ans[i] = res.get(res.size() - 1 - i);
        }

        return ans;
    }
    public static void dfs(int node) {
        Stack<Integer> ed = graph.get(node);
        while(ed != null && !ed.isEmpty()) {
            int next = ed.pop();
            System.out.println("Visiting: "+node+" -> "+next);
            dfs(next);
            res.add(new int[]{node, next});
        }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of pairs: ");
        int n = sc.nextInt();

        int[][] pairs = new int[n][2];
        System.out.println("Enter start and end values:");
        for(int i=0; i<n; i++) {
            System.out.print("Pair "+(i+1)+": ");
            pairs[i][0] = sc.nextInt();
            pairs[i][1] = sc.nextInt();
        }
        System.out.println("\nInput Pairs:");

        for(int[] pair : pairs) {
            System.out.println(Arrays.toString(pair));
        }
        int[][] ans = validArrangement(pairs);

        System.out.println("\nFinal Valid Arrangement:");
        for(int[] pair : ans) {
            System.out.println(Arrays.toString(pair));
        }
    }
}
