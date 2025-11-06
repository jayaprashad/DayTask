/*package String;

public class repeatwords {
public static void main(String[] args) {
	String str="welcome";
	String str1="";
	char arr[]=str.toCharArray();
	int count=0;
	for(int i=0;i<=arr.length-1;i++) {
		for(int j=0;j<=arr.length-1;j++) {
			if(arr[i]==arr[j]) {
				count++;
			}
		}
		System.out.println(arr[i]+"-"+count);
		count=0;
	}
}
}*/

package String;


public class repeatwords {
public static void main(String[] args) {
	String str="welcome";
	char[] ch = str.toCharArray();
	boolean[] b = new boolean[str.length()];

	for (int i = 0; i < ch.length; i++) {
		if (b[i]) continue;
		int c = 1;
		for (int j = i + 1; j < ch.length; j++) {
			if (ch[i] == ch[j]) {
				c++;
				b[j] = true;
			}
		}
		System.out.println(ch[i] + " : " + c);
	}
}
}
