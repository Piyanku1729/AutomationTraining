package pck;

import org.apache.commons.math3.analysis.solvers.RegulaFalsiSolver;

public class ReverseWords {

	public static void main(String[] args) {

		String str = "My name is Priyanka";
		String[] words = str.split(" ");

		String reverseword = "";
		for (String w : words) {
			StringBuilder sb = new StringBuilder(w);
			sb.reverse();
			String reversed = sb.toString();
			
			reverseword = reverseword + reversed  + " ";
		}
		System.out.println("Reverse words are: " + reverseword);
	}

}