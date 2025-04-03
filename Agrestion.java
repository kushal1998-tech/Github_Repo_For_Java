package com.java_practice_set;
//aggrestion hash a relationship
public class Agrestion {
	Address address;
	int id;
	String name;
	
	Agrestion(int id,String name,Address address){
		this.id=id;
		this.name=name;
		this.address=address;
	}
	void display() {
		System.out.println(id+""+name+""+address.city+""+address.state+""+address.country);
	}
	public static void main(String[]args) {
		Address address=new Address("Delhi","delhi","india");
		Address address1=new Address("Kanpur","U.P","India");
		
		Agrestion a=new Agrestion(12,"kushal",address);
		Agrestion a2=new Agrestion(17,"anshu",address1);
		a.display();
		a2.display();
	}
}
