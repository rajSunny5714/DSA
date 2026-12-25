package LeetcodeDSA;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Leetcode672 {
    public static int flipLights(int n, int presses) {
        Set<Integer> set = new HashSet<>();
        int limit = Math.min(n, 6);
        for(int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);
            if(count > presses || (presses - count) % 2 != 0) {
                continue;
            }
            int state = 0;
            for(int i = 0; i < limit; i++) {
                int bulb = i + 1;
                boolean on = true;
                if((mask & 1) != 0) {
                    on = !on;
                }
                if((mask & 2) != 0 && bulb % 2 == 0) {
                    on = !on;
                }
                if((mask & 4) != 0 && bulb % 2 == 1) {
                    on = !on;
                }
                if((mask & 8) != 0 && bulb % 3 == 1) {
                    on = !on;
                }
                if(on) {
                    state |= (1 << i);
                }
            }
            set.add(state);
        }
        return set.size();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        System.out.print("Enter the number of presses: ");
        int p = sc.nextInt();
        int result = flipLights(n, p);
        System.out.print("Output: "+result);
    }
}
