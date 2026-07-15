package Basics;

/*Variable is a container that can hold data and represent data
 * x=100------x is the variable 
 * values of variables can be changed  
 */

/*Datatypes is telling which type of data we are storing 
 * without having datatype we cannot directly store value in variable
 * String name="Abc";----String is datatype and name is variable
 */

public class Variables{
	public static void main(String[] args) {
		
		int a;//variable declaration
		a=10;//assignment/initializing---no need to specify datatype to already declared variable it will show duplicate variable
		int b=100;//declaration+assignment
		
		System.out.println(b);
		b=50;
		System.out.println(b);
		
		
		//approach 1(if belong to different datatype)
		int c=100;
		int s=200;
		int d=20;
		
		//approach 2(same datatype)
		int e,f,g=200;
		
		//approach 3(same datatype)
		int h=100,j=200,l=20;
		System.out.println("value of h is :"+h);//+ concatination operator
		
	}

}
