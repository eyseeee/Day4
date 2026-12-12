package Day4;

public class Greaterorequals {
	public static void main(String[] args) {
		int[] a = {1,2,3,3,8};
		int target = 3;
		for(int i=0;i<a.length-1;i++) {
			if(a[i]>=target) {
				System.out.println("Element found at:"+i);
				break;
			}
		}
	}
}