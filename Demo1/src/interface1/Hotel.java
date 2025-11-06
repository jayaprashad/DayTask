package interface1;

public class Hotel implements veg,nonveg{
    int totalprice =0;
	@Override
	public void chicken() {
		int total =150;
		totalprice+=total;	
		System.out.println("chicken Rate is "+total);
		
	}

	@Override
	public void eggrice() {
		int total =170;
		totalprice+=total;	
		System.out.println("Eggrice Rate is "+total);	
		
	}

	@Override
	public void Tomatorice() {
		int total =180;
		totalprice+=total;	
		System.out.println("TomatoRice Rate is "+total);	
		
	}

	@Override
	public void Curdrice() {
		int total =100;
		totalprice+=total;	
		System.out.println("curdrice Rate is "+total);
		
	}
	public void display() {
		System.out.println("Total price is "+totalprice);
	}
public static void main(String[] args) {
	Hotel h=new Hotel();
	veg v=new Hotel();
	h.chicken();
	v.Curdrice();
	h.eggrice();
	v.Tomatorice();
	h.display();
}
}
