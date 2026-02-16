import java.util.HashSet;
import java.util.Scanner;

public class ElementCheckHashSet {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		HashSet<Integer> hs=new HashSet<Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		System.out.println("Enter Elements : ");
		for(int i=0;i<n;i++) {
			hs.add(sc.nextInt());
		}
		
		System.out.println("Enter Element to check : ");
		int key=sc.nextInt();
		
		if(hs.contains(key)) {
			System.out.println("Element is present !!");
		}
		else
			System.out.println("Element is not present !!");

	}

}
