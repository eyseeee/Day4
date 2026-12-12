package Day4;

public class Reverse_string {
	public static void main(String[] args) {
		String s = "Cool";
		String result = "";
		for(int i=s.length()-1;i>=0;i--){
			result += s.charAt(i);
		}
		System.out.println("Reverse using standard method : "+result);
		//Two pointer approach
		String s1 = "Hello";
		char[] arr = s1.toCharArray();
		int a = 0,b = s1.length()-1;
		while(a<b) {
			char temp = arr[a];
			arr[a] = arr[b];
			arr[b] = temp;
			a++;
			b--;
		}
		System.out.println("Reversed string using two pointer is : "+new String(arr));
	}

}
