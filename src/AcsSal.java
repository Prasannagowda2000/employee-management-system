import java.util.Comparator;

public class AcsSal implements Comparator{
	
	public int compare(Object obj1,Object obj2)
	{
		double e1=((Emp)obj1).sal;
		double e2=((Emp)obj2).sal;
		
		if(e1==e2)
			return 0;
		else if(e1>e2)
			return 1;
		else
			return -1;
	}

}
