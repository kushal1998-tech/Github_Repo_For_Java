package com.java_practice_set;

public class Fizz_problem {
	public static void fizz(int n) {
		for(int i=1;i<=15;i++) {
			 if(i%15==0){
				System.out.println("fizzbuzz");
			}

			else if(i%3==0){
				System.out.println("buzz");
			}
			else if(i%5==0) {
				System.out.println("fizz");
			}
			 
			else {
				System.out.println(i+"/n");
			}
		}
	}
			
			
		
		
		
	
	public static void main(String[]args) {
		Fizz_problem.fizz(15);
	}

}
