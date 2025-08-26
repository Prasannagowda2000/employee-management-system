import java.util.ArrayList;
import java.util.Collections;
import java.util.Vector;

public class ArrayListPractice {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(10);
		a.add(30);
		a.add(50);
		a.add(60);
		a.add(40);
		ArrayList a2=new ArrayList(100);
		a2.add(40);
		a2.add(30);
		a2.add(50);
		a2.add(60);
		a2.add(10);
		a2.add(100);
		a2.add(200);
		a2.set(1, 2323);
		System.out.println(a2);
		System.out.println(a.contains("ashgdfd"));
		
		Vector v=new Vector();
		v.add(10);
		v.add(20);
		v.add(30);
		Vector v2=new Vector(v);
		v2.addAll(v);
		System.out.println(v2);
		System.out.println(v2.elementAt(0));
		
		
	}

}
