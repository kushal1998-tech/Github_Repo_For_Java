package com.java_practice_set;
interface Drwable {
	void draw();
	default void msg() {
		System.out.println("msg");
	}
}
class Rectanglee implements Drwable{
	public void draw() {
		System.out.println("drawble");
	}
	
		
	}
public class Default_methd_in_intrface {
public static void main(String[]args) {
	Drwable d=new Rectanglee();
	d.draw();
	d.msg();
}
}
