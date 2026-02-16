import java.util.HashSet;
import java.util.Scanner;

public class IterateHashSet {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		HashSet<Integer> hs=new HashSet<Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		System.out.println("Enter Elements :");
		for(int i=0;i<n;i++) {
			hs.add(sc.nextInt());
		}
		
		for (Integer x : hs) {
			System.out.println(x);
			
		}

	}

}
