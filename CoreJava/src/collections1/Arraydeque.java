package collections1;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.LinkedList;

public class Arraydeque {
	// Properties
	// Default Capacity - 16
	// no null insertions
	// internal DS- resizable 
	// no indexing 
	//	order of Insertion - follows
	//	Duplicates are allowed
	//	Heterogeneous data is allowed
	//Constructors -3 // zero parameterized ,parameterized(int initialCapaity),zero parameterized(collections)
	// double(twice) capacity 2(current capacity * 3/2 + 1)
	// any method which is available for list is not applicable for array dequeue because ArrayList doesn't implements List
	//there are 3 data structures which can be used to create using ArrayDequeue
			// *Stack -follows LIFO,FILO principles
			// *Queue -follows FIFO principles
			// *Dequeue - default ArrayDequeue methods is same for dequeue 
	
	// how many ways to Access-2 ways
		//For Each - Enhanced for loop
		//Iterator
	   // Descending Iterator
	
	// Heirarchy
		//                Iterable(interface)
		//					 /|\ extend
		//				 Collection(interface)
		//                   /|\ extend
		//               	Queue(interface)
		//                   /|\ extend
		//					Deque(interface)
		//					 /|\ 				
		//  AbstractList      | Implements
		//		/|\ 		  |
		//       |--extend--ArrayDequeue(Class)
	
	//methods
	// add(), addFirst(), addLast(), offer(), offerFirst(), offerLast(), remove(), removeFirst(), removeLast(), poll(), pollFirst(), pollLast(), getFirst(), getLast(), peek(), peekFirst(), peekLast(), push(), pop(), contains(), size(), isEmpty(), clear().
	
	public static void main(String[] args) {
		ArrayDeque a = new ArrayDeque();
		a.add(20);
		a.add(10);
		a.add("HI");
		a.add("HI");
		a.add(50);

		System.out.println(a);
		a.addFirst(45);
		a.addLast(70);
		System.out.println(a);
		a.removeFirst();
		a.removeLast();
		System.out.println(a);
		
		System.out.println(a.peek());
		a.peekFirst();
		a.peekLast();
		System.out.println(a);
		
		System.out.println(a.poll());
		a.pollFirst();
		a.pollLast();
		System.out.println(a);
		a.offer(a);
		System.out.println(a);
		a.offerFirst(a);
		a.offerLast(a);
		System.out.println(a);	

	}

}
