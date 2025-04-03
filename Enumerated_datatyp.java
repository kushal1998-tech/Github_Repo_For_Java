package com.java_practice_set;

public class Enumerated_datatyp {
	enum level{
		low,high,meduim
		
	}
	class A{
		public static void main(String[]args) {
			level myvar= level.meduim;
					switch(myvar) {
					case low:
					System.out.println("low level");
					break;
					case high:
					System.out.println("High level");
					break;
					case meduim:
						System.out.println("meduim level");
						break;
					}
			
			
		}
	}

}
