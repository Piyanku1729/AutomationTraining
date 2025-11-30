package pck;

import java.util.Scanner;

public class PalindromeString {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		
//		String str = sc.nextLine();
//		String reverse = new StringBuilder(str).reverse().toString();
//		
//		if(str.equalsIgnoreCase(reverse)) {
//			System.out.println(str + " is a palindrome string");
//		}
//		else {
//			System.out.println(str + " is not a palindrome");
//		}
//	}
	int num = sc.nextInt();
	String str = String.valueOf(num);
   String rev = new StringBuilder(str).reverse().toString();
   
   if(str.equalsIgnoreCase(rev)){
	   System.out.println(str + "number is a palidrome"); 
   }
   else {
	   System.out.println(str + "number is not palindrome");
	   
   }
   
	 
	}
}
