//null values not allowed 
//duplication allowed
//insertion not allowed
//indexing is not there 
//it uses Hashcode
//it will give priority to the least element
//priority queue is replacement of
package collections;
import java.util.PriorityQueue;
public class Queue1 {
public static void main(String[] args) {
	PriorityQueue<Integer> pq=new PriorityQueue<Integer>();
	pq.add(12);
	pq.add(23);
	pq.add(67);
	pq.add(11);
	pq.add(-89);
	pq.add(11);
	pq.add(0);
	pq.add(-67);
    //pq.add(null);
    //pq.add(null);
	System.out.println(pq);

}
}
