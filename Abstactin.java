package com.java_practice_set;
abstract class Shape{
	abstract void draw();
}
class Rectangle extends Shape{
	void draw() {
		System.out.println("drawing rectangle");
	}
}
class Tringle extends Shape{
	void draw() {
		System.out.println("drawing rectangle");
		
	}
}
class Circle extends Shape{
	void draw() {
		System.out.println("circle drawing");
	}
}

public class Abstactin {
public static void main(String[]args) {
	Shape s=new Rectangle();
s.draw();
}
}
