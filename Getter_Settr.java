package com.java_practice_set;

public class Getter_Settr {
	private int sallary;
private String name;
public int getSallary() {
	return sallary;
}
public String getName() {
	return name;
}
public void setName(String n) {
	name=n;
}
public void setSallary(int i) {
	sallary=i;
}
public static void main(String[]args) {
	Getter_Settr ss=new Getter_Settr();
	ss.setName("kushal");
	ss.setSallary(30000);
	System.out.println(ss.getName());
	System.out.println(ss.getSallary());
}
}

