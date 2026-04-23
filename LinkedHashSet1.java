//dupication not allowed
//Insertion order followed by linkedhashset
//indexing not followed
//
package collections;
import java.util.LinkedHashSet;
public class LinkedHashSet1 {
public static void main(String[] args) {
	LinkedHashSet<Integer> l=new LinkedHashSet<Integer>();
	l.add(12);
	l.add(45);
	l.add(67);
	l.add(12);
	l.add(111);
	l.add(35);
    l.add(null);
	l.add(null);
	System.out.println(l);
}
}
