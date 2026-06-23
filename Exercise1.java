package Day2;
public class Exercise1 {
public static void main(String[] args) {
 double salary[]= {10,000.00,20000.00,17000.00,30000.00,23000.00,60000.00};
 double min=salary[0];
 double max=salary[0];

 for(int i=0;i<salary.length;i++) {
if(salary[i]>max) {
	max=salary[i];
}
else {
	min=salary[i];
}
 }

	
	double sum=0;
for(int j=0;j<salary.length;j++) {
	sum+=salary[j];
	
}
double  average=sum/salary.length;
int count=0;
for(int k=0;k<salary.length;k++) {
	if(salary[k]>average) {
		count++;
	}
}
System.out.println("Maximum Salary:"+max);
System.out.println("Minimum Salary:"+min);
System.out.println("Average:"+sum/salary.length);
System.out.println("Number of empoyees earning above the average salary:"+count);
	}
}
