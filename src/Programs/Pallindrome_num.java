package Programs;

public class Pallindrome_num {
public static void main(String[] args) {
	int a=121;
	int m=a;
	int rev=0;
	while(a!=0) {
		int rem=a%10;
		rev=rev*10+rem;
		a/=10;
		}
	System.out.println(rev);
	if(rev==m) {
		System.out.println("pallindrome");
	}
	else
		System.out.println("not pallindrome");
}
}
