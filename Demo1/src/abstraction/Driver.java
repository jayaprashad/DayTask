package abstraction;

public class Driver extends car {

	@Override
	public void carname() {
		System.out.println("Audi");
		
	}
	public void petrol() {
	}
	public void speed() {
		super.speed();
		System.out.println("runsssss");
	}
	public static void main(String[] args) {
		Driver d=new Driver();
		d.carname();
		d.speed();
		car c=new Driver();
		c.carname();
		c.speed();
		//c.petrol();
	}

}
