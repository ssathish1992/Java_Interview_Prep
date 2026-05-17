package C5_MapInterface;
import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
	public static void main(String[] args)
	{
		LinkedHashMap lhm1= new LinkedHashMap();
		lhm1.put("Daddy", "9894490905");
		lhm1.put("Ranjit", "8220833052");
		lhm1.put("sundu", "7204225431");
		lhm1.put("mom", "8220833051");
		lhm1.put("Ranjit", "7204225431");//key not duplicate it replace the value//value can be duplicate
		System.out.println(lhm1.keySet());
		System.out.println(lhm1.get("sundu"));
	}
}
