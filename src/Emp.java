
public class Emp implements Comparable {

 String name;
	 int eid;
 double sal;
 
 Emp(String name,int eid,	double sal)
	{
		this.name=name;
		this.eid=eid;
		this.sal=sal;
	}
 public String toString() {
	 return name;
 }
 public int compareTo(Object obj)
 {
	 if(this.eid==((Emp)obj).eid)
	 {
		 return 0;
	 }
	 else if(this.eid>((Emp)obj).eid)
		 return 1;
	 else
		 return -1;
 }

}
