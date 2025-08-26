import java.util.LinkedList;
import java.util.PriorityQueue;

public class QueuePractise {

	public static void main(String[] args) {
		PriorityQueue l=new PriorityQueue();
		l.offer(100);
		l.offer(20);
		l.offer(320);
		l.offer(40);
	System.out.println(l);
//	l.poll();
//	System.out.println(l);
//	System.out.println(l.peek());
	while(!(l.isEmpty()))
	{
		System.out.println(l.poll());
	}
	System.out.println(l);
}}
