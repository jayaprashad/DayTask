package arrays;

public class ArrDemo {
public static void main(String[] args) {
	int arr[]= {22,33,44,55,66};
	for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
	}
	for(int i:arr) {
		System.out.println(i);
	}
}
}
