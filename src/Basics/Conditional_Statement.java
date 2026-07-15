package Basics;

public class Conditional_Statement {
public static void main(String[] args) {
	// if condition
	
	if(10>5) {
		System.out.println("if is true");
	}
	System.out.println();
	
	int person_age=20;
	if(person_age>=18) {
		System.out.println("if is true and person is eligible");
		}
	System.out.println();
	// if only one line no curly brackets needed 
	
	//if else statement
	int person_age1=15;
	if(person_age1>=18) {
		System.out.println("if is true and person is eligible");
		}
	else {
		System.out.println("if is false -- else is executing -- person is not eligible");
	}
	
	
	System.out.println();
	//  if else ladder 
	int num=-10;
	if(num>0) {
		System.out.println("positive num");
	}
	else if(num<0) {
		System.out.println("negative number");
	}
	else {
		System.out.println("num is 0");
	}
	
	System.out.println();
	
	//nested if else
	if(true) {
		if(10<20) {
			System.out.println("nested if is true");
		}
		else {
			System.out.println("nested else");
		}
	}
	else {
		System.out.println("outer else ");
	}
	
	
	
}
}
