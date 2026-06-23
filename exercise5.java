package Day2;

public class exercise5 {

	public static void main(String[] args) {
		int[][] departments = new int[3][]; 
		departments[0] = new int[]{101, 102, 103}; 
		departments[1] = new int[]{201, 202}; 
		departments[2] = new int[]{301, 302, 303, 304}; 
		int count=0,total=0;
int count1=0,total1=0;
int count2=0,total2=0;

for(int i=0;i<departments[0].length;i++) {
	count++;
	total+=departments[0][i];
}
for(int i=0;i<departments[1].length;i++) {
	count1++;
	total1+=departments[1][i];
}
for(int i=0;i<departments[2].length;i++) {
	count2++;
	total2+=departments[2][i];
}
System.out.println("department1:"+count);
System.out.println("department1:"+total);
System.out.println("department2:"+count1);
System.out.println("department2:"+total1);
System.out.println("department3:"+count2);
System.out.println("department3:"+total2);
	}

}
