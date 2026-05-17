package O1_Static_And_NonStatic_Members;

class Notebook
{
	int price;
	String brand;
	int no_pages;
	String type;
	String size;
	public void open()
	{
		System.out.println("Opening the notebook");
	}
	public void turnpage()
	{
		System.out.println("Turning page of the notebook");
	}
	public void close()
	{
		System.out.println("Closing the notebook");
	}
}
class Pen
{
	int cost;
	String mftr;
	String inktype;
	String inkcolor;
	public void write()
	{
		System.out.println("Writing with the pen");
	}
	public void draw()
	{
		System.out.println("Drawing  with the pen");
	}
	public void refill()
	{
		System.out.println("Refilling the pen");
	}
}

public class Example 
{

	public static void main(String [] args)
	{
		System.out.println("program starts......");
		Notebook nb=new Notebook();
		nb.price=20;
		nb.brand="classmate";
		nb.no_pages=200;
		nb.type="unruled";
		nb.size="long notebook";
		System.out.println("price of notebook is "+nb.price);
		System.out.println("brand of notebook is "+nb.brand);
		System.out.println("no_pages of notebook is "+nb.no_pages);
		System.out.println("type of notebook is "+nb.type);
		System.out.println("size of notebook is "+nb.size);
		System.out.println("==================================");
		Pen pn=new Pen();
		pn.cost=15;
		pn.inkcolor="blue";
		pn.inktype="gel";
		pn.mftr="cello";
		System.out.println("cost of pen is "+pn.cost);
		System.out.println("inkcolor of pen is "+pn.inkcolor);
		System.out.println("inktype of pen is "+pn.inktype);
		System.out.println("mftr of pen is "+pn.mftr);
		System.out.println("==================================");

		nb.open();
		pn.write();
		nb.turnpage();
		pn.write();
		pn.draw();
		pn.refill();
		nb.close();
		
		
		System.out.println("program ends........");	
	}
}
