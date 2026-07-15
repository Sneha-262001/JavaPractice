package Basics;
/*operator is a symbol that performs different operations 
 * "+"---addition
 * "="---assignment operator
 * int a=20,b=20;
 * int c=a+b;-----a and b are operands ---- + is operator
 * operands ---variable used with operators
 */
public class Operators {
	public static void main(String[] args) {
		
	
	//arithmetic operators---numeric type of data 
	int a=20,b=10;
	 int c=a+b;//additional //30
	 int d= a-b;// substraction //10
	 int e=a*b;//multiplication //200
	 int f=a/b;//division---quotent value //2
	 int g=a%b;//modulus dividion--- return remainder //0
	System.out.println(a+" "+b+" "+c+" "+d+" "+e+" "+f+" "+g);
	
	//Relational/comparision operators--- always return boolean value
	System.out.println(a>b);//true
	System.out.println(a<b);//false
	System.out.println(a>=b);//true
	System.out.println(a<=b);//false
	System.out.println(a!=b);//true
	System.out.println(a==b);//false
	String s="asdf";
	String s1="asd";
	System.out.println(s == s1);//false
	System.out.println(s != s1);//true
	System.out.println(s.equals(s1));//false--- compares content in string
	//with string we cannot use < ,> ,<= ,>=
	//with boolean we cannot use < ,> ,<= ,>=
	//with objects we cannot use < ,> ,<= ,>=
	
	Object o1=new Object();
	Object o2=new Object();
	
	System.out.println(o1 == o2);//false --compare object reference
	
	
	//logical operators-- returns boolean value 
	boolean x=true;
	boolean y=false;
	System.out.println(x&&y);//false
	System.out.println(x||y);//true
	System.out.println(!x);//false
	System.out.println(!y);//true
	
	boolean bl=10>20;
	System.out.println(bl);//false
	
	boolean bs=20>10;
	System.out.println(bs);//true
	
	System.out.println(bl&&bs);//false
System.out.println(bl||bs);	//true

//combination of relational and logical

System.out.println((10>20) && (20>10));//false


//incremental(++) and decremental(--) operators 

//case 1
int o=10;
o++;//o=o+1;
System.out.println("increment:"+o);//11
o--;
System.out.println("decrement:"+o);//10

//case 2---post increment
int q=10;
int res=q++;
System.out.println("increment case2:"+res);//10---first assignment then increment
System.out.println("increment case2:"+q);//11

int res2=q--;
System.out.println("decrement case2:"+q);//10
System.out.println("decrement case2:"+res2);//11

int res1=++q;
System.out.println("pre"+res1);//11---first increment then assign

int res3=--q;
System.out.println("pre dec:"+res3);//10 --first decrement and then assign 
/*a++ ---- a=a+1;--post 
 * ++a --- pre
 */
	
//Assignment opperator
int z=10;
z+=5;
System.out.println("z:"+z);
z-=5;
System.out.println("z:"+z);

z*=2;
System.out.println("z:"+z);

z/=2;
System.out.println("z:"+z);

z%=2;
System.out.println("z:"+z);



//conditional /ternary operator
//syntax:   var=exp?res1:res2;
 
int v=100,w=200;
int k=(v>w)?v:w;
System.out.println("k:"+k);

//if expression is true res1 if false res2

String ss="asdf";
String sa="asf";
String sh=(ss==sa)?ss:sa;
System.out.println("string sh:"+sh);

int person_age=30;
String elig=(person_age>=18)?"eligible" : "not";
System.out.println("eligibility:"+elig);

	}
}
/*Relational can be used between 2 variables ---it can be any datatype
 * logical only with boolean variable
 * == --- relational operator ---compare value and return true/false
 * = ---- assign a value to variable 
 */