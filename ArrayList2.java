//ArrayList is an implemented class of List interface
//ArrayList is used to store multiple data as well as different type of data
//ArrayList follows indexing
//ArrayList follows insertion order
//ArrayList can store duplicate values too
//ArrayList allows any no of null values
//ArrayList can grow automatically in a size as per requirement
//Default size of the ArrayList is 10
//ArrayIndexOutOfBoundException===>In arrays
//StringIndexOutOfBoundException===>In strings
//IndexOutOfBoundException===>In collections
//add();
//size()
//get();
//remove();
//set();
//isEmpty();
//contains();
//indextOf();
//lastIndexOf();
//reversed();
//addAll();
//iterator can iterate the elements only in Forword  direction
//ListIterator iterate the elements in both direction
//we can use in only list      
//collection.reverse();used to reverse the list
package collections;
import java.util.ArrayList;
import java.util.Iterator; 
import java.util.ListIterator;
public class ArrayList2{
public static void main(String[] args) {
ArrayList<Object> al=new ArrayList<Object>();
		al.add(0,100);
		al.add(1,"anjali");
		al.add(2,95.34);
		al.add(3,null);
		al.add(4,null);
		al.add(5,'A');
	    al.add(6,"anjali");
		System.out.println(al);
		System.out.println();
	System.out.println(al.get(0));	
	ArrayList<String>bl=new ArrayList<String>();
	bl.add("anjali");
    bl.add("samruddhi");
    bl.add("aniket");
    System.out.println();
    System.out.println(bl);
System.out.println();
al.addAll(bl);
System.out.println(al);
System.out.println();
System.out.println(bl);
System.out.println();
//ABOVE WE SAW OUTPUT WAS ONEBY ONE in front of each other
//if we want one on next line another then us method from given below
System.out.println("=============Iterating by using for loop==============");
for(int i=0;i<al.size();i++) {
	System.out.println(al.get(i));
}
System.out.println("=======Iterating by using for each loop=======");
for(Object s:al) {//for(type_of_values_you_are_adding   ref_var  : fro_where_the_data_came)
	System.out.println(s);
}

System.out.println("=========Iterating by using Iterator method===========");
Iterator<Object> itr = al.iterator();
while(itr.hasNext()) {
	System.out.println(itr.next());
}

//List_Iterator is just used for list
System.out.println("========Iteating by using LIst iterator method in forword direction ===========");
ListIterator<Object>ltr=al.listIterator();
while(ltr.hasNext()) {
	System.out.println(ltr.next());
}
System.out.println("========Iteating by using LIst iterator  in backword direction===========");
ListIterator<Object> ltr1 = al.listIterator(al.size());
while(ltr1.hasPrevious()) {
    System.out.println(ltr1.previous());
}
}
}
