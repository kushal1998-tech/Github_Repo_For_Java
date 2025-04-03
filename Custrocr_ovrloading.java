package com.java_practice_set;

public class Custrocr_ovrloading {
	int id;
	String name;
	Custrocr_ovrloading(){
		id=457;
		name="Anshu";
	}
	Custrocr_ovrloading (int myid,String myname){
		id=myid;
		name=myname;
	}
	public static void main(String[]args) {
		Custrocr_ovrloading c=new Custrocr_ovrloading();
		//this call the default construct
		Custrocr_ovrloading s=new Custrocr_ovrloading(56,"kushal");
		//this call perameterized constrcr
		
	}

}
