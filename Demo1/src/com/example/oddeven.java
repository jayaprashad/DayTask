package com.example;

import javax.swing.JOptionPane;

public class oddeven{
public static void main(String[] args) {
	int a=Integer.parseInt(JOptionPane.showInputDialog("Enter the first number"));
	if(a%2==0) {
		JOptionPane.showMessageDialog(null, "Even");
	}
	else {
		JOptionPane.showMessageDialog(null, "odd");
	}

	
	
}
}
 