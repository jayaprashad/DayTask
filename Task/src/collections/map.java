package collections;
import java.util.*;
public class map {
	public static void main(String[] args) {
		Map<String, Integer> marks = new HashMap<>();
		marks.put("Math", 90);
		marks.put("Science", 85);

		System.out.println("Math marks: " + marks.get("Math"));

	}
	
}
