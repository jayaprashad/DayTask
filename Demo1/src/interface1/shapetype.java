package interface1;

public class shapetype implements Shapes {

	@Override
	public void Draw() {
		System.out.println("Draw");
		
	}
	public void triangle() {
		System.out.println("Triangle");
	}
public static void main(String[] args) {
	shapetype s=new shapetype();
	s.Draw();
	s.triangle();
	Shapes a=new shapetype();
	a.Draw();
	//a.triangle();
}
}
