package Programs;

public class ReverseNumber {
public static void main(String[] args) {
	int a=123;
	int rev=0;
	while(a!=0) {
		int rem=a%10;//gets last number/digit
		rev=rev*10+rem;//append it to rev variable
		a/=10;//remove last digit
		
	}
	System.out.println(rev);
}
}
