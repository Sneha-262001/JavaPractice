package Basics;
/*datatype -represent type of data
 * primitive---- can store one  value at a time
 * ex: int a=10;
 * non primitive---- can store multiple values in a single variable
 * ex: int [] a=new int[100];---a[5]--will give 4th value
 */

public class Datatypes {
public static void main(String[] args) {
	//numeric datatypes
	int a=100,b=200;
	System.out.println(a+" "+b);
	System.out.println(a+b);
	System.out.println("sum of a+b is:"+a+b);//sum of a+b is:100200
	System.out.println("sum of a+b is:"+(a+b));//sum of a+b is:300
	
	byte by=120;
	System.out.println("byte:"+by);
	
	short s=4567;
	System.out.println("short:"+s);
	
	long l=1234567890567l;//without literal int is out of range
System.out.println("long:"+l);	

//float f=12.4567890;//cannot convert double to float
float f=12.4567890F;
System.out.println("float:"+f);

double d=34.4567;
System.out.println("double:"+d);

char c='A';
System.out.println("char:"+c);

String sh="asdfgh";
System.out.println("string:"+sh);

//char ch='abc';//cannot store multiple character
//String ch='asd';//double quotes

boolean bl=true;//used to store status
System.out.println("boolean:"+bl);

//boolean b="true";//invalid
//String bl=true;//invalid

//final int m=10;
//m=20;//final variable cannot be assigned

//int n=100;
//n="dfgh";// not possible because java is statically typed programming language

}
}
/* int a=100;---can change the value anytime
 * const int a=100;---other language
 * final int a=10;
 * */
