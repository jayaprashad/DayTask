package String;

public class Stringpri {
public static void main(String[] args) {
	String str1="welcome to java program";
	//System.out.println(str1.repeat(3));
	String arr[]=str1.split(" ");
	for(int i=0;i<arr.length;i++) {
		System.out.println( arr[i]);
	}
}
}

