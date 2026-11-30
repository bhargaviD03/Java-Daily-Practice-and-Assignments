package collections1;

import java.util.LinkedList;

public class Linkedlist {
	//Properties
	//Depresion data allocation
	//Default capacity - Zero(0)
	//Heterogeneous Data -  allowed
	//Null insertions - allowed and Duplicate Null insertions -allowed
	//order of insertion - follows
	//Internal data Structure -Doubly linked list
	//constructors - 2
	  // * zero parameterized 
	 //  * Collections
	
	//there are 3 data structures which can be used to create using Linked List
		// *Stack -follows LIFO,FILO principles
		// *Queue -follows FIFO principles
		// *Dequeue - default linked list methods is same for dequeue 
	
	// No resizable
	
	
	// Time Complexity
		// Insert At Random-O(1)
		// Insert At Front and End -O(n)
	
	
	//Methods
	 //addFirst(),addLast(),removeFirst(),removeLast(),getFirst(),getLast(),offer(),push(), pop(),
	//peekFirst(),peekLast(),pollFirst(),pollLast(),peek(),poll(),offerFirst(),offerLast()
	
	// Heirarchy
	//                Iterable(interface)
	//					 /|\ extend		   /
	//				 Collection(interface) ---extends---Queue
	//                   /|\ extend        \            /|\
	//					List(interface)                  |extends
	//					 /|\ 							 |
	//  AbstractList      | Implements			      Deque
	//		/|\ 		  |                             /|\
	//       |--extend--Linked List(Class)|--implements--|
	
	// how many ways to Access-4 ways
		// For Loop
		//For Each - Enhanced for loop
		//Iterator
		//Listiterator
	
//	### **Advantages**
//
//	- Easy insertion and deletion at both ends.
//	- Implements List and Deque.
//	- No fixed array capacity.
//
//	### **Disadvantages**
//
//	- Accessing an element by index requires traversal.
//	- Requires extra memory for node references.
//
	
	public static void main(String[] args) {
		LinkedList li = new LinkedList();
		li.add(20);
		li.add(10);
		li.add(null);
		li.add("HI");
		li.add(null);
		System.out.println(li.get(0));
		li.getFirst();
		li.getLast();
		System.out.println(li);
		li.addFirst(45);
		li.addLast(70);
		System.out.println(li);
		li.removeFirst();
		li.removeLast();
		System.out.println(li);
		
		System.out.println(li.peek());
		li.peekFirst();
		li.peekLast();
		System.out.println(li);
		
		System.out.println(li.poll());
		li.pollFirst();
		li.pollLast();
		System.out.println(li);
		li.offer(li);
		System.out.println(li);
		li.offerFirst(li);
		li.offerLast(li);
		System.out.println(li);	
	}

}
