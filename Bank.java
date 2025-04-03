package com.java_practice_set;
// exmple od method overriding
 class Bankkk {
 public int getRateofIntrst() {
	 return 0;
 }
}
class SBI extends Bankkk{
	public int  getRateofIntrst()
{
		return 8;
}
}
class HDFC extends Bankkk{
	public int getRateofIntrst() {
		return 10;
	}
}
class Panjab extends Bankkk{
	public int getRateofIntrst()
{
		return 7;
		}
}
class Barodara extends Bankkk{
	public int  getRateofIntrst()
{
		return 5;
		}
}
class Bank {
	public static void main(String[]args) {
		SBI s=new SBI();
		HDFC hc=new HDFC();
		Panjab p=new Panjab();
		Barodara b=new Barodara();
		System.out.println( s.getRateofIntrst());
		System.out.println( hc.getRateofIntrst());
		System.out.println(p.getRateofIntrst());
		System.out.println(b.getRateofIntrst());
	}
}