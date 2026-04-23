package collections;
import java.util.ArrayList;
/*collection is used to store a group of data which can be of anytype
collection is used to store objects
collection Framework=>collection is a group of data of anytype and the
framework means it provides different types of classes and interfaces to
work with collection*/
//collection introduced in java 1.2/2 version
//collections taking Wrapper class object to store data....
//Wrapper classes
//integer--->Integer
//float--->Float
//byte--->Byte
//char--->Char
//public class ArrayList1 {
//public static void main(String[] args) {
//Integer x=2;
//Integer y=4;
////	System.out.println(x+y);
////	int a=10;
//ArrayList<Integer>al=new ArrayList<Integer>();
//al.add(x);
//al.add(y);
//al.add(100);
//al.add(23);
//System.out.println(al);
//}	
//}

public class ArrayList1{
	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList<Integer>();
		Integer x=100;
		Integer y=200;
		//System.out.println(x+y);
		//Integer c=>valid
		//int c= =>converts to Integer=>valid	
		al.add(x);
	    al.add(y);
	    al.add(42);
	    System.out.println(al);
	}
}