package com.coforge.assignment2;
import java.util.Scanner;

public class ReverseNumberAndStrings {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int reverseNum = 0;

        while (num != 0) {
            int digit = num % 10;
            reverseNum = reverseNum * 10 + digit;
            num = num / 10;
        }

        System.out.println("Reversed Number: " + reverseNum);

        sc.nextLine();
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String reversedStr = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversedStr = reversedStr + str.charAt(i);
        }

        System.out.println("Reversed String: " + reversedStr);

        sc.close();
    }
}
