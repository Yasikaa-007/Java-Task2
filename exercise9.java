package Day2;

class Employee{
	int EmployeeId;
	String EmployeeName;
	String Department;
	Double Salary;
	Employee(int EmployeeId,String EmployeeName,String Department,Double Salary){
		this.EmployeeId=EmployeeId;
		this.EmployeeName=EmployeeName;
		this.Department=Department;
		this.Salary=Salary;
	}
	void display() {
		System.out.println("Enter the Employee Id:"+EmployeeId);
		System.out.println("Enter the Employee Name:"+EmployeeName);
		System.out.println("Enter the Department:"+Department);
		System.out.println("Enter the Salary:"+Salary);
	}
	
}
public class exercise9{
	public static void main(String[] args) {
		Employee emp=new Employee(101,"Arul","IT",35000.00);
		emp.display();
	}
}
