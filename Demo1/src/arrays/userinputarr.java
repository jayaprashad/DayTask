package arrays;

import java.util.Scanner;

public class userinputarr {
public static void main(String[] args) {
	int arr[]=new int[5];
	Scanner sc=new Scanner(System.in);
	int count=0;
	for(int i=0;i<arr.length;i++) {
		System.out.println("enter the number");
		arr[i]=sc.nextInt();
	}
	int sum=0;
	for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
		sum+=arr[i];
		if(arr[i]<40) {
			count++;
		}
	}
	int avg=sum/arr.length;
	System.out.println(avg);
	System.out.println(count+" "+"subject is fail");
}
}
