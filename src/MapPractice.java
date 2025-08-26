import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapPractice {

	public static void main(String[] args) {
		HashMap h1=new HashMap();
		h1.put(1, "Hi");
		h1.put(2, "Hello");
		h1.put(3, "Byy");
		//h1.clear();
		System.out.println(h1.isEmpty());
		System.out.println(h1.containsKey(4));
		System.out.println(h1.containsKey(1));
		
		System.out.println(h1.containsValue("Hi"));
		
		System.out.println(h1.containsValue("qqweqwe"));
		
		
		
		System.out.println(h1.size());
		HashMap h2=new HashMap();
		h2.putAll(h1);
		System.out.println(h2);
		System.out.println(h2.equals(h1));
		
		System.out.println(h2.values());
		
		System.out.println(h2.get(1));
		System.out.println(h2.remove(1));
		System.out.println(h2);
		
		//Set k=h2.keySet();
		for(Object keys:h2.keySet())
		{
			System.out.println(keys);
		}
		
		for(Object value:h1.values())
		{
			System.out.println(value);
		}
		for(int i=1;i<=h1.size();i++)
		{
			System.out.println(h1.get(i));
		}
		
		HashMap<Integer,String>  entries=new HashMap();
		entries.put(1,"Prasanna");
		entries.put(2,"Pavan");
		entries.put(3,"Lokesh");
		
		for (Map.Entry<Integer,String> entry:entries.entrySet())
		{
			System.out.println(entry);
		}
		
		for (Map.Entry<Integer,String> entry:entries.entrySet())
		{
			System.out.println(entry.getValue());
		}
	}

}
