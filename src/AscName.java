import java.util.Comparator;

public class AscName implements Comparator {
	public int compare(Object obj1,Object obj2)
	{
		String e1=((Emp)obj1).name;
		String e2=((Emp)obj2).name;
		
		if(e1.compareTo(e2)==0)
			return 0;
		else if(e1.compareTo(e2)>0)
			return 1;
		else
			return -1;
	}

}
