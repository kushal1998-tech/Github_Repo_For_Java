package com.java_practice_set;

public class Encapsulationn {
	public static void main(String[]args) {
		Account a=new Account();
		a.setAccountenum(475532556);
		a.setName("anshu");
		a.setEmail("anshu@gn,kjk");
		a.setAmounte(500);
		System.out.println(a.getAccountenum());
		System.out.println(a.getName());
		System.out.println(a.getEmail());
		System.out.println(a.getAmounte());
	}

}
