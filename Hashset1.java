package collections;
//duplication not allowed 
//Insertion order not followed
//Indexing is alos not allowed
//only one null value is allowed
//its parent class is set
//HashSet uses hashcode to store elememts
//hashcode is  unique code
//All ArrayList method are present here except 
//get(),set(),indexOf(),LastIndexof()
 import java.util.HashSet;
public class Hashset1 {
public static void main(String[] args) {
	HashSet<Integer>hs=new HashSet<Integer>();
	hs.add(12);
	hs.add(21);
	hs.add(67);
	hs.add(111);
	hs.add(98);
	hs.add(null);
	hs.add(null);
	System.out.println(hs);
System.out.println(hs.hashCode());
}
}
