package com.example;

public class prime {
public static void main(String[] args) {
	int a=1;
	int count=0;
	for(int i=1;i<=Math.sqrt(a);i++) {
		if(a%i==0) {
			count++;
		}
	}
	if (count<=1) {
		System.out.println("its prime");
	}
	else {
		System.out.println("not prime");
	}
}
}
