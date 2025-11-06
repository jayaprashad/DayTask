package interface1;

public class Sbibank implements Loan {

	@Override
	public void interesrate(int amount) {
		int total=(int)(amount*15/100);
		System.out.println(total);
	}

}
