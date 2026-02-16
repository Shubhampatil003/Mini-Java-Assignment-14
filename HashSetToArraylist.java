import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class HashSetToArraylist {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		HashSet<Integer> hs=new HashSet<Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		System.out.println("Enter Elements :");
		for(int i=0;i<n;i++) {
			hs.add(sc.nextInt());
		}
		
		System.out.println("Entered Elements are :");
		ArrayList<Integer> list=new ArrayList<Integer>(hs);
		
		for (Integer x : list) {
			System.out.println(x);
			
		}
		
				

	}

}
