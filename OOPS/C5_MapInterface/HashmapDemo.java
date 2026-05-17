package C5_MapInterface;

import java.util.HashMap;

public class HashmapDemo {

	public static void main(String[] args) 
	{
		HashMap hm1= new HashMap();
		hm1.put("Daddy", "9894490905");
		hm1.put("Ranjit", "8220833052");
		hm1.put("sundu", "7204225431");
		hm1.put("mom", "8220833051");
		hm1.put("Ranjit", "7204225431");//key not duplicate it replace the value//value can be duplicate
		System.out.println(hm1.keySet());
		System.out.println(hm1.get("sundu"));

	}

}
