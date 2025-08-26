
public class Employee implements Comparable {

	private String name;
	private int eid;
	private double sal;
	
	Employee(String name,int eid,	double sal)
	{
		this.name=name;
		this.eid=eid;
		this.sal=sal;
	}

	@Override
	public int compareTo(Object o) {
		if(this.sal==((Employee)o).sal)
			return 0;
		else if(this.sal>((Employee)o).sal)
			return 1;
		else
			return 0;
	}
	
	public String getName()
	{
		return name;
	}
	
	public int getEid()
	{
		return eid;
	}
	public double getSal()
	{
		return sal;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	
	public void setEid(int eid)
	{
		this.eid=eid;
	}
	
	public void setSal(double sal)
	{
		this.sal=sal;
	}

}
