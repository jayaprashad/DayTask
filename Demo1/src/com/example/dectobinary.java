package com.example;

public class dectobinary {
public static void main(String[] args) {
	int a=27;
	String rem="";
	int b =0;
	while(a >0) {
	     b=a%2;
		rem=rem+b;
		a=a/2;
	}
	System.out.println(rem);
}
}
