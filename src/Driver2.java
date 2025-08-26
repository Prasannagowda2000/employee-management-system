import java.util.ArrayList;
import java.util.Collections;

public class Driver2 {

	public static void main(String[] args) {
ArrayList a=new ArrayList();
a.add(new Emp("Prasanna",3,50000));
a.add(new Emp("Pavan",1,80000));
a.add(new Emp("Kiran",2,70000));

System.out.println(a);
//Based on eid
Collections.sort(a);
System.out.println(a);
//Based on sal
Collections.sort(a,new AcsSal());

System.out.println(a);
//Based on name
Collections.sort(a,new AscName());

System.out.println(a);
	}

}
