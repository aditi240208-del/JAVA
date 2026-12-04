package PACK1;
class Add{
	int a;
	int b;
	Add(int a,int b){
		this.a=a;
		this.b=b;
		System.out.println(a+b);
	}
}
class Sub extends Add{
	Sub(int a,int b){
	super(a,b);
	System.out.println(a-b);
	}
}
class Mult extends Sub{
	Mult(int a,int b){
		super(a,b);
		System.out.println(a*b);
		}
}
public class Operations {

	public static void main(String[] args) {
		Mult c = new Mult(10, 5);

	}

}
