package com.java_practice_set;
class Animals{
	 void sound() {
}
}
	 class Doggss extends Animals{
		void bark() {
			System.out.println("haww");
		}
		
	 }
	 class Catttts extends Doggss{
		 void mewww() {
			 System.out.println("mewwwoo mewwwo");
		 }
	 }
	 class Hierarical_Inheritance{
		 public static void main(String[]args) {
			Catttts b=new Catttts();
			b.bark();
			b.mewww();
			
		 }
	 }
	 
	 


