package LeetcodeDSA;

import java.util.HashMap;
import java.util.Scanner;

public class Leetcode2295 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] nums = new int[n];
        System.out.println("Enter array elements:");
        for(int i=0; i<n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.print("Enter number of operations: ");
        int m = sc.nextInt();

        int[][] operations = new int[m][2];
        System.out.println("Enter operations (oldValue & newValue):");
        for(int i=0; i<m; i++) {
            operations[i][0] = sc.nextInt();
            operations[i][1] = sc.nextInt();
        }

        int[] result = arrayChange(nums, operations);
        System.out.println("Array Elements After Replacement:");
        for(int i=0; i<result.length; i++) {
            System.out.print(result[i]+" ");
        }
    }
    public static int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            map.put(nums[i], i);
        }
        for(int i=0; i<operations.length; i++) {
            int oldValue = operations[i][0];
            int newValue = operations[i][1];
            int index = map.get(oldValue);
            nums[index] = newValue;
            map.remove(oldValue);
            map.put(newValue, index);
        }
        return nums;
    }
}

//            Example

//Input:
//    Enter number of elements: 2
//    Enter array elements:
//    1 2
//    Enter number of operations: 3
//    Enter operations (oldValue & newValue):
//    1 3
//    2 1
//    3 2

//Output:
//    Array Elements After Replacement:
//    2 1