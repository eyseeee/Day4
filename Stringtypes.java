package Day4;

public class Stringtypes {
	public static void main(String[] args) {
		String s1 = "Java";
		StringBuilder s2 = new StringBuilder("Python");
		StringBuffer s3 = new StringBuffer("C++");
		System.out.println("S1:"+s1);
		System.out.println("S2:"+s2);
		System.out.println("S3:"+s3);
		//string concat
		String a = "Java";
		String b = a;
		System.out.println("a:"+a);
		System.out.println("b:"+b);
		a = a.concat(" Lab");
		System.out.println("Post modification");
		System.out.println("a:"+a);
		System.out.println("b:"+b);
	}

}