package interface1;

public class Icicbank implements Loan {

	@Override
	public void interesrate(int amount) {
		int total=amount*10/100;
		System.out.println(total);
	}

}
