package Day4;
import java.util.*;
public class Patterns {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		int n = sc.nextInt();
		//A->Z
		for(int i=0;i<26;i++) {
			System.out.print((char)(i+65)+" ");
		}
		System.out.println();
		//Z->A
		for(char ch='Z';ch>='A';ch--) {
			System.out.print(ch + " ");
		}
		System.out.println();
		//1 1 1 1 - 2 2 2 2 - 3 3 3 3 - 4 4 4 4
		for(int i = 1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		System.out.println();
		// 1 2 3 4 - 1 2 3 4 - 1 2 3 4 - 1 2 3 4
		for(int i = 1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println();
		//a a a a - b b b b - c c c c - d d d d (caps)
		for(int i = 1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print((char)(i+64)+" ");
			}
			System.out.println();
		}
		System.out.println();
		//a b c d - a b c d - a b c d - a b c d 
		for(int i = 1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print((char)(j+96)+" ");
			}
			System.out.println();
		}
		System.out.println();
		//making string a pattern
		System.out.println("Enter word:");
		String s = sc.next();
		char[] c = s.toCharArray();
		for(int i = 0;i<c.length;i++) {
			for(int j=0;j<c.length;j++) {
				System.out.print(c[i]+" ");
			}
			System.out.println();
		}
		System.out.println();
		//reverse of the string
		for(int i = c.length-1;i>=0;i--) {
			for(int j=0;j<c.length;j++) {
				System.out.print(c[i]+" ");
			}
			System.out.println();
		}
		System.out.println();
		//string but if its sid -> s i d - s i - s
		for(int i = c.length-1;i>=0;i--) {
			for(int j=0;j<=i;j++) {
				System.out.print(c[j]+" ");
			}
			System.out.println();
		}
		//4 4 4 4 - 3 3 3 3 -2 2 2 2 - 1 1 1 1
		for(int i = n;i>0;i--) {
			for(int j=1;j<=n;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		System.out.println();
		//4 3 2 1 - 4 3 2 1 - 4 3 2 1 - 4 3 2 1
		for(int i = n;i>0;i--) {
			for(int j=n;j>0;j--) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println();
		//1 - 1 2 - 1 2 3 - 1 2 3 4( for getting 1 - 2 2 - 3 3 3 -> use i)
		for(int i = 1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println();
		//4 4 4 4 - 3 3 3 - 2 2 - 1( for getting 4 3 2 1 - 3 2 1 -> use j)
		for(int i = n;i>0;i--) {
			for(int j=i;j>0;j--) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		System.out.println();
		
		sc.close();
	}
}