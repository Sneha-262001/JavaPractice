package Basics;
/*initialization(where to start)
 * condition(how many times)
 * increment/decrement
 */


/*if u want to execute atleast once without checking condition --- do while 
 * if iteration is known in advance----for loop
 * if u are uncertain about number of iteration and loop  terminates on condition ---- while 
 */

public class Loops {
public static void main(String[] args) {
	
	//while loop
	System.out.println("while executing");
	
	//print from 1-10
	int a=1;//initialization
	while(a<=10) {//condition
		System.out.print(a+" ");
		a++;//increment
	}
	
	System.out.println();
	System.out.println();
	System.out.println("do while executing");
	//do while
	int b=1;
	do {
		System.out.print(b+" ");
		b++;
	}
	while(b<=10);
	
	System.out.println();
	System.out.println();
	System.out.println("for loop executing");
	for(int i=0;i<=10;i++) {
		System.out.print(i+" ");
	}
	
	System.out.println();
	System.out.println();
	
	//while without condition
	System.out.println("while loop without condition");
	int c=1;
	while(true) {
		System.out.print(c+" ");
		c++;
		if(c==11) {
			break;
		}
		
	}
	
}
}
