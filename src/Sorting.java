import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.PriorityQueue;
import java.util.TreeSet;

public class Sorting {

	public static void main(String[] args) {
		ArrayList<Employee> a=new ArrayList<>();
		a.add(new Employee("Pavan",5,100000));
		a.add(new Employee("Prasanna",4,200000));
		a.add(new Employee("Kiran",3,900000));
		a.add(new Employee("Loki",2,800000));
		//System.out.println(a);
		//Collections.sort(a);
		//System.out.println(a);
		
		ArrayList a2=new ArrayList();
		a2.add(100);
		a2.add(500);
		a2.add(300);
		a2.add(400);
		
		MyComparator m=new MyComparator();
		
		Collections.sort(a2,m);
		
		System.out.println(a2);
		
		TreeSet t=new TreeSet(m);
		
		t.addAll(a2);
		
		System.out.println(t);
		
		PriorityQueue p= new PriorityQueue(new MyComparator());
		p.addAll(a2);
		while(!(p.isEmpty()))
		{
			System.out.println(p.poll());
		}
		
		
	}

}
