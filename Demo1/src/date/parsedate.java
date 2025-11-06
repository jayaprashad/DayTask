package date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class parsedate {
public static void main(String[] args) throws ParseException {
	String str="22/05/2025";
	SimpleDateFormat f=new SimpleDateFormat("dd/mm/yy");
	Date d=f.parse(str);
	System.out.println(d.getYear()+1900);
}
}
