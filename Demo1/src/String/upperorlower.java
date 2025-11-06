package String;

public class upperorlower {
public static void main(String[] args) {
	String str1="WeLcOmE";
	String str2="";
	for(int i=0;i<str1.length();i++) {
		if(Character.isLowerCase(str1.charAt(0))) {
			str2+=Character.isUpperCase(str1.charAt(0));
		}
		else {
			str2+=Character.toLowerCase(str1.charAt(0));
		}
		}
	System.out.println(str2);
}
}
