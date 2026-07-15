package Programs;

public class Print_WeekName_With_Switch {
public static void main(String[] args) {
	int week_num=2;
	switch(week_num) {
	case 1: System.out.println("sunday");
	break;
	case 2:System.out.println("monday");
	break;
	case 3:System.out.println("tuesday");
	break;
	case 4:System.out.println("wednesday");
	break;
	case 5:System.out.println("thursday");
	break;
	case 6:System.out.println("friday");
	break;
	case 7:System.out.println("saturday");
	break;
	default:System.out.println("invalid");
	}
}
}
// without break next statements also get executed without checking case 
// break is not used with default because it is the last statement 