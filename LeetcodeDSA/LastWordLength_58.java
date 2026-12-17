package LeetcodeDSA;

import java.util.Scanner;

public class LastWordLength_58 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String: ");
        String str = sc.nextLine();

        LastWordLength_58 obj = new LastWordLength_58();
        int result = obj.lengthOfLastWord(str);
        System.out.println("Last Word Length is: "+result);
    }
    public int lengthOfLastWord(String s) {
        int length = 0;
        int i = s.length()-1;
        while(i >= 0 && s.charAt(i) == ' ') {
            i--;
        }
        while(i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }
        return length;
    }
}
