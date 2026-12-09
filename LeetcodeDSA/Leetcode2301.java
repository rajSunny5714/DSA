package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode2301 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = sc.nextLine();

        System.out.print("Enter substring: ");
        String sub = sc.nextLine();

        System.out.print("Enter number of mappings: ");
        int n = sc.nextInt();

        char[][] mappings = new char[n][2];
        System.out.println("Enter mappings:");
        for(int i=0; i<n; i++) {
            mappings[i][0] = sc.next().charAt(0);
            mappings[i][1] = sc.next().charAt(0);
        }
        System.out.println("Output: "+matchReplacement(s, sub, mappings));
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


// input taking example 1:

//    Enter string: fool3e7bar
//    Enter substring: leet
//    Enter number of mappings: 3
//    Enter mappings:
//    e 3
//    t 7
//    t 8

//    Output: true

// input taking example 2:
//     Enter string: fooleetbar
//     Enter substring: f00l
//     Enter number of mappings: 1
//     Enter mappings:
//     o 0
//     Output: false