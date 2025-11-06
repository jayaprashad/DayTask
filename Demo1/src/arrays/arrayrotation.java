package arrays;

public class arrayrotation {
public static void main(String[] args) {
	int arr[]= {1,2,3};
	int arr2[]=new int[3];
	int length=arr.length;
	for(int i=0;i<3;i++) {
		arr2[length -1-i]=arr[i];
	}
	for(int i:arr2) {
		System.out.print(i);
	}
}
}
