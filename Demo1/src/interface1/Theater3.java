package interface1;

public class Theater3 implements Malayalammovies,Tamilmovies{

	@Override
	public void goodbadugly(int a) {
		System.out.println("ticket price of lokha"+a);
		
	}

	@Override
	public void mersal(int a) {
		System.out.println("ticket price of mersal"+a);
		
	}

	@Override
	public void lokha(int a) {
		System.out.println("ticket price of goodbadugly"+a);
		
	}

	@Override
	public void pramalu(int a) {
		System.out.println("ticket price of pramalu"+a);
		
	}

}
