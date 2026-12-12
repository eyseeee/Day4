package Day4;
import java.util.*;
public class Strings {
	public static void main(String[] args) {
		String s1 = String.join("-", "red", "blue","green");
		System.out.println("Joining strings : "+s1);
		int n = 123;
		String s2 = String.valueOf(n);
		System.out.println("Converting int to str : "+s2);
		String s3 = "Hello";
		System.out.println("Repeated string : "+s3.repeat(2));
		char[] conv = s3.toCharArray();
		System.out.println("Converted to char array : "+Arrays.toString(conv));
		String s4 = " ";
		System.out.println("To check if string s4 is blank : "+s4.isBlank());
		System.out.println("To check if string s4 is empty : "+s4.isEmpty());	
		String s5 = "Hello good morning we are learning java";
		String[] arr = s5.split(" ");
		for(String a:arr) {
			System.out.println(a+"   ");
		}
		System.out.println();
		String s6 = "A1B2C3";
		System.out.println("To remove all numbers using replace All : "+s6.replaceAll("[0-9]",""));
		System.out.println("To replace a specific character : "+s3.replace("l","w"));
		String s7 = "  Ja  va  ";
		System.out.println("Removing trailing and ending spaces using strip : "+s7.strip());
		System.out.println("Removing trailing and ending spaces using trim : "+s7.trim());
		System.out.println("Length of s6 : "+s6.length());
		System.out.println("First character in s6 : "+s6.charAt(0));
		System.out.println("Substring using only start : "+s5.substring(6));
		System.out.println("Substring using only start : "+s5.substring(6,10));
		//equals,equalsIgnoreCase,compareTo,contains,indexOf,lastIndexOf,startsWith,endsWith,toUpperCase,toLowerCase
	}

}
