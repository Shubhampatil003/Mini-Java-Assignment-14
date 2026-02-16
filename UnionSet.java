
import java.util.HashSet;
import java.util.Scanner;

public class UnionSet {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		HashSet<Integer> hs=new HashSet<Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		System.out.println("Enter Elements of 1st set :");
		for(int i=0;i<n;i++) {
			hs.add(sc.nextInt());
		}
		
		HashSet<Integer> hs1=new HashSet<Integer>();
		
		System.out.println("Enter M:");
		int m=sc.nextInt();
		
		System.out.println("Enter Elements of 2nd set :");
		for(int i=0;i<m;i++) {
			hs1.add(sc.nextInt());
		}

		HashSet<Integer> Union=new HashSet<Integer>(hs);
		Union.addAll(hs1);
		System.out.println("Union of sets is :");
		for (Integer x : Union) {
			System.out.println(x + " ");
			
		}
		
		HashSet<Integer> Inter=new HashSet<Integer>(hs);
		Inter.retainAll(hs1);
		System.out.println("Intersection of sets is :");
		for (Integer x : Inter) {
			System.out.println(x + " ");
			
		}
	}

}
