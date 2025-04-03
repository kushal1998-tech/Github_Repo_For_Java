package com.java_practice_set;

public class constructor_overloading {
	int id;
	String name;
	constructor_overloading(){
		id=45;
		name="kushal";
		System.out.println(id+""+name);
	}
	constructor_overloading(int id,String name){
		this.id=id;
		this.name=name;
	}
public static void main(String[]args) {
	constructor_overloading c1=new constructor_overloading(12,"anshu");
	constructor_overloading c=new constructor_overloading();
}
}
