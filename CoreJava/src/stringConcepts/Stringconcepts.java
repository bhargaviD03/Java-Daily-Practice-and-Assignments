package stringConcepts;

public class Stringconcepts {
	// String is immutable   StringBuilder is mutable   StringBuffer is mutable
//performance	slower                 faster           slower than StringBuilder
//storage 		in Heap                in Heap                   in Heap
//IntroducedIN  JDK 1.0                JDK 5                     JDK 1.0
	//            none              Not-Synchronized          Synchronized
public static void main(String[] args) {
	String st = "Hello" + " ";
	st = st.concat("World!");
	System.out.println(st);
	
	StringBuilder check = new StringBuilder("Java Fullstack");
	StringBuilder build = new StringBuilder("Java");
	build.append(" "+"Fullstack");
	System.out.println(build.charAt(0));
	System.out.println(build.length());
	System.out.println(build.indexOf("a"));
	System.out.println(build.lastIndexOf("a"));
	System.out.println(build.codePointAt(1));
	System.out.println(build.codePointBefore(3));
	System.out.println(build.codePointCount(1,6));
	System.out.println(build.equals(check));//compare reference 
	System.out.println(build.compareTo(check));//gives the gap of letter count
	System.out.println(build.deleteCharAt(3));
	System.out.println(build.isEmpty());
	System.out.println(build.substring(3));
	System.out.println(build.compareTo(check));
	System.out.println(check);
	System.out.println(build);
	
	StringBuffer c = new StringBuffer("Bi");
	StringBuffer b = new StringBuffer("Bi");
	System.out.println(b.equals(b));
	System.out.println(b.equals(c));
	
	
}

	
	

}
