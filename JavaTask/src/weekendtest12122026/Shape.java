package weekendtest12122026;

import java.util.Scanner;

public class Shape {
	Scanner sc = new Scanner(System.in);
	
public void CalculateArea() {
	System.out.println("Area:");
}

public static class Rectangle  extends Shape{
	@Override
	public void CalculateArea() {
		System.out.println("Enter the length:");
		int l=sc.nextInt();
		System.out.println("Enter the Breadth:");
		int b=sc.nextInt();
		double area=2*(l+b);
		System.out.println("Area:"+area);
	}
}
public static class Circle  extends Shape{
	@Override
	public void CalculateArea() {
		System.out.println("Enter the length:");
		int r=sc.nextInt();
		double area=Math.PI*r*r;
		System.out.println("Area:"+area);
	}
}
	public static void main(String[] args) {
			Shape s;
			
	        s = new Rectangle();
	        s.CalculateArea();

	        s = new Circle();
	        s.CalculateArea();
	}

}
