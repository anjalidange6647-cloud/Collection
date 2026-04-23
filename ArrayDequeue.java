package collections;
import java.util.ArrayDeque;
//null values not allowed
//insertion order is preserved in the linkedlist
//it follows FIFO principal to store data
//it is replacement of stack
//arraydequeue follows fifo as well as lifo
public class ArrayDequeue {
public static void main(String[] args) {
	ArrayDeque<Integer>a=new ArrayDeque<Integer>();
a.add(12);
a.add(-11);
a.add(-11);
a.add(34);
a.add(56);
a.add(-23);
a.add(78);
//a.add(null);
System.out.println(a);
System.out.println(a.peekFirst());
System.out.println(a.peekLast());
System.out.println(a.pop());
System.out.println(a);
System.out.println(a.pollFirst());
System.out.println(a);
System.out.println(a.pollLast());
System.out.println(a);
System.out.println(a.poll());
}
}
