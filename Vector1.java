//vector is a old class
//vector is a Synchronized class
//vector is thread safe class
//all remaining properties are the same as the ArrayList
//vector is slow as compared to ArrayList
//vector came in java 1.0 version
package collections;
import java.util.Vector;
public class Vector1 {
public static void main(String[] args) {
	Vector<Integer> v=new Vector<Integer>();
	v.add(12);
	v.add(23);
	v.add(76);
	v.add(67);
	System.out.println(v);
}
}
