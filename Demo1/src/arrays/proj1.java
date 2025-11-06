package arrays;

import java.util.Scanner;

public class proj1 {
	String[] arr;
	int size;
	Scanner sc=new Scanner(System.in);
	 void add() {
		System.out.println("enter the size element");
		size=sc.nextInt();
		arr = new String[size];
		for(int i=0;i<size;i++) {
			System.out.println("enter the product to add");
			arr[i]=sc.next();
		}
	}
	 void display() {
		 for(int i=0;i<size;i++) {
			 System.out.println(arr[i]);
		 }
	 }
//	 void deleteelement() {
//		 System.out.println("enter product to delete");
//		 String delete =sc.next();
//		 for(int i=0;i<size;i++) {
//			 if(arr[i]!=delete) {
//				 System.out.println(arr[i]);
//			 }
//		 }
//	 }
	 
public static void main(String[] args) {
	proj1 obj=new proj1();
	obj.add();
	obj.display();
	//obj.deleteelement();
  }
}

