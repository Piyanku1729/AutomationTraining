package pck;

import java.util.Scanner;

public class ReverseString {
	
	public static void main(String[] args) {

		String str = "Priyanka";
		 String rev = "";
		 
		 StringBuilder sb = new StringBuilder(str);
		StringBuilder reverse = sb.reverse();
		 System.out.println(reverse);
	}
		 

}
