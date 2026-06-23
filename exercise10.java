package Day2;

class Person{
	String name;
	int age;
	Person(String name,int age){
		this.name=name;
		this.age=age;
}
}
class Employee1 extends Person{
	String employeeId;
	String Department;
	Employee1(String name,int age,String employeeId,String Department){
		super(name,age);
	
		this.employeeId=employeeId;
		this.Department=Department;
	}

void display() {
	System.out.println("Enter the Name:"+name);
	System.out.println("Enter the Age:"+age);
	System.out.println("Enter the Employee Id:"+employeeId);
	System.out.println("Enter the Department:"+Department);
}
}

public class exercise10{
	public static void main(String[] args) {
		Employee1 p=new Employee1("Arul",22,"f101","Java Department");
		p.display();
	}
}