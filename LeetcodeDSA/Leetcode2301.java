package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode2301 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String s = sc.nextLine();

        System.out.println("Enter substring:");
        String sub = sc.nextLine();

        System.out.println("Enter number of mappings:");
        int n = sc.nextInt();

        char[][] mappings = new char[n][2];

        System.out.println("Enter mappings:");
        for(int i=0; i<n; i++) {
            mappings[i][0] = sc.next().charAt(0);
            mappings[i][1] = sc.next().charAt(0);
        }
        System.out.println(matchReplacement(s, sub, mappings));
    }
    public static boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];
        for(char[] m : mappings) {
            map[m[0]][m[1]] = true;
        }
        for(int i=0; i<=s.length()-sub.length(); i++) {
            boolean match = true;
            for(int j=0; j<sub.length(); j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);
                if(a!=b && !map[a][b]) {
                    match = false;
                    break;
                }
            }
            if(match) {
                return true;
            }
        }
        return false;
    }
}
