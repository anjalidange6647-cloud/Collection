package collections;
import java.util.Stack;
//its a legecy class(old class)
//his parent is Vector
//Stack is a Sysnchronized class
//Stack is theread safe class
//stack uses LIFO principal to store data
//peek()--->used to get peek element of the stack
//remaining all points are of arraylist
//
public class Stack1 {
public static void main(String[] args) {
	Stack<Integer> s=new Stack<Integer>();
	s.add(23);
	s.add(56);
	s.add(213);
	s.add(67);
	s.add(12);
	System.out.println(s.peek());
	System.out.println(s.pop());
}
}
