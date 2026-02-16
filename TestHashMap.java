import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Scanner;

public class TestHashMap {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		HashMap<Integer, Integer> hm=new HashMap<Integer, Integer>();
		
		hm.put(1, 101);
		hm.put(2, 102);
		hm.put(3, 103);
		hm.put(4, 104);
		hm.put(5, 105);
		
		for (Entry<Integer, Integer> x : hm.entrySet()) {
			System.out.println(x);
			
		}
	}

}
