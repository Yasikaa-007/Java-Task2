package Day2;
import java.util.Scanner;
public class exercise6 {

	public static void main(String[] args) {
		
Scanner sc=new Scanner(System.in);
String email=sc.nextLine();

if(email.contains("@")&&email.contains(".")&&email.contains("Company")&&email.contains("com")) {
	System.out.print("Valid Company Email");
}
else {
	System.out.print("Invalid Company Email");
}
	}

}
