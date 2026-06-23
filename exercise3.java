package Day2;
import java.util.Scanner;
public class exercise3 {
	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int[] number=new int[n];
int index=0;
for(int i=0;i<n;i++) {
	number[i]=sc.nextInt();
}
for(int i=0;i<n;i++) {
	if(number[i]!=0) {
		number[index]=number[i];
		index++;
	}
	
}
while(index<number.length) {
number[index]=0;
index++;
}
for(int i=0;i<n;i++) {
	System.out.println(number[i]+" ");
}
	}
}
