package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode1201 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        System.out.print("Enter the value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter the value of b: ");
        int b = sc.nextInt();
        System.out.print("Enter the value of c: ");
        int c = sc.nextInt();

        System.out.print("Output: "+nthUglyNumber(n,a,b,c));
    }
    public static int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2000000000L;
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);
        while(low < high) {
            long mid = low + (high - low)/2;
            long cnt = mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ac + mid/abc;
            if(cnt < n) {
                low = mid+1;
            } else {
                high = mid;
            }
        }
        return (int) low;
    }
    public static long gcd(long a, long b) {
        while(b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public static long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}
