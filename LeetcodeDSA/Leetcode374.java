package LeetcodeDSA;

import java.util.Scanner;

/**
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

class GuessGame {
    static int pick;

    public int guess(int num) {
        if (num > pick) {
            return -1;
        } else if (num < pick) {
            return 1;
        } else {
            return 0;
        }
    }
}
public class Leetcode374 extends GuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Enter pick: ");
        pick = sc.nextInt();

        Leetcode374 obj = new Leetcode374();
        int res = obj.guessNumber(n);
        System.out.println("Output: "+res);
    }
    public int guessNumber(int n) {
        int l = 1;
        int h = n;

        while(l <= h) {
            int m = l + (h-l) / 2;
            int res = guess(m);

            if(res == 0) {
                return m;
            } else if(res == -1) {
                h = m-1;
            } else {
                l = m+1;
            }
        }
        return -1;
    }
}