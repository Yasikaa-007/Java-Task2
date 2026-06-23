package Day2;

public class exercise4 {

	public static void main(String[] args) {
	int[][] student= {{90,92,89,87},
			{89,90,95,94},{93,91,92,94}
			};
	int topper=0;
	int maxmark=0;
		for(int i=0;i<student.length;i++)	{
			int total=0;
			for(int j=0;j<student[0].length;j++){
				total+=student[i][j];
			}
			double avg=total/student[i].length;
			System.out.println("total:"+total);
			System.out.println("avg:"+avg);
			if(total>maxmark) {
				maxmark=total;
				topper=i+1;
			}
		}

		System.out.println("topper:"+topper);
	}

}
