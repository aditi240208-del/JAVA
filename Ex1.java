package PACK1;
class Employe{
	int employeeId;
	Employe(int empId){
		employeeId=empId;
	}
	void display() {
		System.out.println("Employee ID:"+employeeId);
	}
}
class Manager extends Employe{
	String department;
	Manager(int empId,String department){
		super(empId);
		this.department=department;
	}
	void display() {
		super.display();
		System.out.println("department:"+department);
	}
}
class SeniorManager extends Manager{
	int teamsize;
	SeniorManager(int empId,String department,int teamsize){
		super(empId,department);
		this.teamsize=teamsize;
	}
	void display() {
		super.display();
		System.out.println("team size:"+teamsize);
	}
}
public class Ex1 {
	public static void main(String[] args) {
		SeniorManager S= new SeniorManager(101,"R&D",30);
		S.display();
	}

}
