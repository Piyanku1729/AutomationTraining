package pck;

import java.util.Scanner;

public class RevNumber {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
    
		String str = String.valueOf(num);
		StringBuilder sb = new StringBuilder(str);
		StringBuilder reverse = sb.reverse();
		System.out.println("Reverse number is: " + reverse);

	}
}

