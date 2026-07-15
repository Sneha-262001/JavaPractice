package Programs;

public class Count_Num_even_odd {
public static void main(String[] args) {
	int a=123456789;
	int even=0;
	int odd=0;
	while(a>0) {
		int b=a/=10;
		if(b%2==0) {
			even++;
			
		}
		else {
			odd++;
		}
	}
	System.out.println("even:"+even);
	System.out.println("odd:"+odd);
	System.out.println("done");
}
}
