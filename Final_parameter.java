package com.java_practice_set;

public class Final_parameter {
	 void cube (final int n) {
		n=n+3; 
	 n*n*n;}
	
public static void maion(String[]args) {
	Final_parameter f=new Final_parameter();
	f.cube(7);
}
}
