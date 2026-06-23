package Day2;
import java.util.Scanner;
public class exercise2 {
public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
	int[] number=new int[n];
	for(int i=0;i<n;i++) {
		number[i]=sc.nextInt();
	}

	int largest=number[0];
	int secondlargest=number[0];
	for(int i=0;i<n;i++) {
	if(number[i]>largest){
		secondlargest=largest;
		largest=number[i];
	}
	else if(number[i]>secondlargest&&number[i]!=largest) {
		secondlargest=number[i];
	}
	}
	System.out.println("Secondlargest"+secondlargest);
	}
	}
