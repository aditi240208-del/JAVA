package PACK1;
class Animal{
	String name="animal";
	void display() {
		System.out.println("this is animal");
		}
}
class Dog extends Animal{
	String name="dog";
	void display() {
		System.out.println("this is dog");
	}
	void show() {
		System.out.println("animal name:"+super.name);
		super.display();
		System.out.println("dog name:"+name);
		display();
	}
}
public class SuperDemo {
	public static void main(String[] args) {
		Dog d= new Dog();
		d.show();
	}

}
