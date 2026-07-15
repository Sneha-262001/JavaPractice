package Programs;

public class Sum_of_Digits {
public static void main(String[] args) {
	int a=1234;
	int sum=0;
	while(a>0) {
		

		int b=a%10;
		sum=sum+b;
		a/=10;
				
	}
	System.out.println(sum);
}
}
