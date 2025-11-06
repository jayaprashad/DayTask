package Outer; 

import pack.Calc;

public class Demo extends Calc{
public static void main(String[] args) {
	Calc.add(10,20);
	Demo sc = new Demo();
	sc.sub(10,20);
	
}
}
