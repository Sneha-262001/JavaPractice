package Programs;

public class CountDigitsInNumber {
public static void main(String[] args) {
	//by using string mathods
	int a=1234567;
	String s=String.valueOf(a);//converts number to string
	int count=s.length();//counts the characters in the string
	System.out.println(count);
	
	//for loop 
	int c=0;
	for(int i=a;i>0;i/=10) {//i/=10----removes last digit from the number
		c++;
	}
	System.out.println(c);
	
	//while loop
	int d=0;
	while(a>0) {
		a/=10;
		d++;
	}
	System.out.println(d);
}
}
