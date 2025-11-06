package com.example;

public class bintodecmial {
public static void main(String[] args) {
	int value=11011;
	int i=0;
	int sum=0;
	int rem=0;
	while(value>0) {
		int last=value/10;
		sum+=last*(int)Math.pow(2, last);
		i++;
		rem=sum+rem;
	}
	System.out.println(sum);
}
}
