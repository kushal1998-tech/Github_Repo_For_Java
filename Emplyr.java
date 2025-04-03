package com.java_practice_set;

public class Emplyr {
	Address address;
	int id;
	String name;
	Emplyr (int id,String name, Address address){
		
		this.id=id;
		this.name=name;
		this.address=address;
		
	}
	void Display() {
		System.out.println(id+" "+name);
		System.out.println(address.city+""+address.state+""+address.country);
	}

	public static void main(String[]args) {
		Address add=new Address("Aligarh","UP","india");
		Address add1=new Address("Kanpur","UP","india");
		Emplyr e=new Emplyr(12,"kushal", add);
		Emplyr e1=new Emplyr(14,"anshu",add1);
		e.Display();
		e1.Display();
	}
}
