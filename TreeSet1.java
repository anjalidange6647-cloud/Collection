package collections;
import java.util.TreeSet;
public class TreeSet1 {
	//Duplication not allowed
	//Indexing not allowed
	//Null Values are not allowed
	//TreeSet uses HashCode to store the values
	//insertion order not followed
	//null values are not allowed
	//TreeSet is used to sort our data
	//it sorts our data in ascending order
	public static void main(String[] args) {
		TreeSet<Integer> ts=new TreeSet<Integer>();
		ts.add(12);
		ts.add(45);
		ts.add(67);
		ts.add(12);
		ts.add(111);
		ts.add(11);
	System.out.println(ts);
	System.out.println("===========================");
	TreeSet<String> ts2=new TreeSet<String>();
	ts2.add("anjali");
	ts2.add("aditi");
	ts2.add("mariya");
	ts2.add("ankita");
	ts2.add("varsha");
	ts2.add("sakshi");
System.out.println(ts2);
	}
}
