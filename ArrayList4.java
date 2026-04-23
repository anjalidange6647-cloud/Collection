package collections;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
public class ArrayList4 {
public static void main(String[] args) {
	ArrayList<Integer>al=new ArrayList<Integer>();
	List<Integer> nums11=new ArrayList<Integer>();
	List<Integer>nums=Arrays.asList(1,2,3,4,5,6);
	System.out.println(nums);
	List<String>nums1=Arrays.asList("ram","shyam","hari");
	System.out.println(nums1);
	List<Studentt> no=Arrays.asList(new Studentt("ram",1,"pune"),new Studentt("shyam",2,"mumbai"),new Studentt("dyan",3,"hydrabad"));
System.out.println(no);
}
}
