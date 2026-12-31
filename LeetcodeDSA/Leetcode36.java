package LeetcodeDSA;

import java.util.HashSet;
import java.util.Scanner;

public class Leetcode36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] board = new char[9][9];
        System.out.println("Enter Sudoku Board (9 x 9):");
        System.out.println("Enter '.' for empty cells.");
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                board[i][j] = sc.next().charAt(0);
            }
        }
        boolean result = isValidSudoku(board);
        if(result) {
            System.out.println(result+"Valid Sudoku Board");
        } else {
            System.out.println(result+"Invalid Sudoku Board");
        }
    }
    public static boolean isValidSudoku(char[][] board) {
        HashSet<String> set = new HashSet<>();
        for(int i=0; i<9; i++) {
            for(int j=0; j<9; j++) {
                if(board[i][j] == '.') {
                    continue;
                }
                char ch = board[i][j];
                String row = ch + "in row" + i;
                String col = ch + "in col" + j;
                String box = ch + "in box" + (i / 3) + "-" + (j / 3);
                if(!set.add(row) || !set.add(col) || !set.add(box)) {
                    return false;
                }
            }
        }
        return true;
    }
}
