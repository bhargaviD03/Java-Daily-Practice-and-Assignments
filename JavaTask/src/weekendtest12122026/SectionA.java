package weekendtest12122026;

import java.util.Scanner;

public class SectionA {
	Scanner sc= new Scanner(System.in);
	public void swaptwonumbersusingtemp() {
		int temp;
	int a=sc.nextInt();
	System.out.println("Enter the value of b:");
	int b=sc.nextInt();
	 System.out.println("Before swapping a:"+a);
	 System.out.println("Before swapping b:"+b);
	temp=b;
	b=a;
	a=temp;
	 System.out.println("After swapping a:"+a);
	 System.out.println("After swapping b:"+b);
	}
	
	public void leapyear() {
		System.out.println("Enter the year:");
		int year=sc.nextInt();
		if( year%400==0 || (year%4==0 && year%100!=0)) {
			System.out.println("Leap year");
		}else {
			System.out.println("Not a Leap year");
		}
		
	}
	
	public void multiplicationtable() {
		System.out.println("Enter the table number:");
		int table=sc.nextInt();
		int mul;
		for(int i=1;i<=10;i++) {
			mul=table*i;
			System.out.println(table+"X"+i+"="+mul);
		}
	}

	public void breakandcontinue() {
	    
	        for (int i = 1; i <= 5; i++) {
	            if (i == 3) {
	                break;
	            }
	            System.out.println(i);
	        }

	        for (int i = 1; i <= 5; i++) {
	            if (i == 3) {
	                continue;
	            }
	            System.out.println(i);
	        }
	  }
	
	public void noOfCharacters() {
		 System.out.println("Enter a string:");
		   String s = sc.nextLine();
		     int count = 0;
		 for (char ch : s.toCharArray()) {
		       count++;
		    }
		   System.out.println("Number of characters: " + count);
		    }

	public static void main(String[] args) {
		
		SectionA s=new SectionA();
		s.swaptwonumbersusingtemp();
		s.leapyear();
		s.multiplicationtable();
		s.breakandcontinue();
		s. noOfCharacters();
	}

}
