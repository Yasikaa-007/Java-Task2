package Day2;
import java.util.Scanner;
public class exercise7 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	String sentence=sc.nextLine();
	
	String[] words=sentence.split(" ");
	int count=0;
	for(int i=0;i<words.length;i++) {
		count++;
	}
System.out.println("Count of the word:"+count);
	}

}
