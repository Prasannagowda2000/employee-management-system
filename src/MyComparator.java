import java.util.Comparator;

public class MyComparator implements Comparator {

	public int compare(Object ob1,Object ob2) {
		int i=(Integer)ob1;
		int j=(Integer)ob2;
		if(i==j)
			return 0;
		else if(i>j)
			return -1;
		else
			return 1;
		
	}

}
