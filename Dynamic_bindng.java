package com.java_practice_set;


class Anmll{
	void eat() {
		System.out.println();
	}
}









public class Dynamic_bindng extends Anmll {
	void eat() {
		System.out.println("is eating");
	}
public static void main(String[]args){
	Anmll a=new Dynamic_bindng();
	a.eat();
}

}
