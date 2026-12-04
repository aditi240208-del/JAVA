package PACK1;
class Employee{
	int employID;
	String name;
	double salary;
	static int empcount;
	public Employee(int employID,String name, double salary) {
		this.employID=employID;
		this.name=name;
		this.salary=salary;
		empcount++;
	}
	void calculateSalary() {
		double hra=salary*0.2;
		double da=salary*0.1;
		System.out.println(salary+da+hra);
	}
	void display() {
		System.out.println("ID: "+employID);
		System.out.println("name: "+name);
		System.out.println("basic salary: "+salary);
		calculateSalary();
	}
}
public class Demo {

	public static void main(String[] args) {
		Employee e1= new Employee(101,"aditi",50000);
		Employee e2= new Employee(102,"pratyusha",50000);
		Employee e3= new Employee(103,"princy",70000);
		Employee e4= new Employee(104,"aashi",70000);
		e1.display();
		e2.display();
		e3.display();
		e4.display();
		System.out.println("employee count: "+Employee.empcount);
	}

}