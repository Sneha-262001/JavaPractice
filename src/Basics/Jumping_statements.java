package Basics;
/*jumping statements are break and continue
 * we use them along with loops and conditional statement 
 */

public class Jumping_statements {
	public static void main(String[] args) {
		//break statement
		for(int i=1;i<=10;i++) {
			if(i==5) {
				break;//exit the loop -- it should be the last statement if we write any statement we get unreachable code
			}
			System.out.print(i+" ");
		}
		System.out.println();
		//continue
		for(int a=1;a<=10;a++) {
			if(a==5) {
				continue;//the number is skipped and not printed and continued with next number
			}
			System.out.print(a+" ");
		}
		
	}
}
