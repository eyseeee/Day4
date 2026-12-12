package Day4;

public class Stringbuffers {
	public static void main(String[] args){
		StringBuffer s1 = new StringBuffer("Hello");
		s1.append(" Java");
        System.out.println(s1.toString());
		s1.insert(0, "Inserted ");
		System.out.println(s1.toString());
		s1.delete(0, 9);
		System.out.println(s1.toString());
		s1.deleteCharAt(5);
		System.out.println(s1.toString());
		s1.replace(5, 9,  " Python");
		System.out.println(s1.toString());
		System.out.println((s1.reverse()).toString());
		s1.reverse();
		s1.setCharAt(0, 'h');
		System.out.println(s1.toString());
		System.out.println(s1.charAt(0));
		System.out.println(s1.length());
		System.out.println(s1.capacity());
		s1.ensureCapacity(100);
		System.out.println(s1.capacity());
		s1.setLength(5);
		System.out.println(s1.toString());
		//substring,indexOf,lastIndexOf
	}

}
