package C5_MapInterface;
import java.util.TreeMap;

public class TreeMapDemo {

	public static void main(String[] args) 
	{
		TreeMap<String,String> tm1= new TreeMap<String,String>();
		tm1.put("Daddy", "9894490905");
		tm1.put("Ranjit", "8220833052");
		tm1.put("sundu", "7204225431");
		tm1.put("mom", "8220833051");
		tm1.put("Ranjit", "7204225431");//key not duplicate it replace the value//value can be duplicate
		System.out.println(tm1.keySet());
		System.out.println(tm1.get("sundu"));
	}

}
