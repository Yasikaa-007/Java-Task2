package Day2;
import java.util.Scanner;
public class exercise8 {

	public static void main(String[] args) {
		System.out.println("Enter the mobile number:");
Scanner sc=new Scanner(System.in);
String mobile=sc.nextLine();
StringBuffer sb=new StringBuffer(mobile);
for(int i=0;i<6;i++) {
	sb.setCharAt(i, '*');
}
System.out.println("Masked mobile number:"+sb);
	}

}
