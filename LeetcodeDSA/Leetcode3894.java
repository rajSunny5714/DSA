package LeetcodeDSA;

import java.util.Scanner;

public class Leetcode3894 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter timer: ");
        int t = sc.nextInt();
        String result = trafficSignal(t);
        System.out.print("Output: "+result);
    }
    public static String trafficSignal(int timer) {
        if(timer == 0) {
            return "Green";
        } else if(timer==30) {
            return "Orange";
        } else if(timer>30 && timer<=90) {
            return "Red";
        } else {
            return "Invalid";
        }
    }
}
