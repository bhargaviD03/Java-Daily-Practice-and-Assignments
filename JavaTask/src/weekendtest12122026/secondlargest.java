package weekendtest12122026;

import java.util.Scanner;

public class secondlargest {

	public static void main(String[] args) {
		secondlargest  s = new secondlargest();

		Scanner sc= new Scanner(System.in);

		System.out.println("Enter array size:");
		int n = sc.nextInt();

		int[] ar = new int[n];

        System.out.println("Enter array elements:");
        
		 for(int i=0;i<=n;i++) {
			ar[i]=sc.nextInt();
			  
		 }

}