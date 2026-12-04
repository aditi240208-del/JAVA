package PACK1;
class Person{
	String name;
	int age;
	Person(String n,int a){
		name=n;
		age=a;
	}
}
class Student extends Person{
	int marks;
	Student(String n,int a,int m){
		super(n,a);
		marks=m;
	}
}
public class ConstructorDemo {
	public static void main(String[] args) {
		Student s= new Student("aditi",18,40);
		System.out.println("name:"+s.name);
		System.out.println("age:"+s.age);
		System.out.println("marks:"+s.marks);

	}

}