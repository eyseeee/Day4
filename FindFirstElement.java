package Day4;
import java.util.*;
public class FindFirstElement {
	public static void main(String[] args) {
		int target = 2;
		ArrayList<Integer> h = new ArrayList<>();
		h.addAll(Arrays.asList(1,2,2,2,3,5));
		System.out.println(h.indexOf(target));
		//also the last instance of the element
		System.out.println(h.lastIndexOf(target));
		//to remove duplicates
		Set<Integer> s = new HashSet<>(h);
		System.out.println(s);
	}

}
