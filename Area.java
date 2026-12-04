package PACK1;

public class Area {
	public double area(int side){
		return side*side;
	}
	public double area(double length,double breadth){
		return length*breadth;
	}
	public double area(double radius){
		return 3.14*radius*radius;
	}
	public static void main(String[] args) {
		Area a1=new Area();
		 System.out.println("AREA OF CIRCLE   "+a1.area(5.00));
		 System.out.println("AREA OF RECTANGLE   "+a1.area(6,8));
		 System.out.println("AREA OF SQUARE   "+a1.area(7));
	}
}