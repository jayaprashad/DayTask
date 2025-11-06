package arrays;

public class jumpStatement {
public static void main(String[] args) {
	first:
		for(int i=0;i<=5;i++) {
			second:
				for(int j=0;j<=5;j++) {
					if(j==2)  {
						break first;
					}
					System.out.println(i+" "+j);
				}
		}
}
}
 