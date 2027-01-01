package collection_framework;

import java.util.Objects;

public class Third {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Car c1=new Car(500000,"mustage");
	Car c2=new Car(500000,"mustage");
	
	System.out.println(c1.hashCode());
	System.out.println(c2.hashCode());
	System.out.println(c1.equals(c2));
			
	}

}
class Car{
	int price;
	String name;
	
	public Car(int price,String name) {
		this.price=price;
		this.name=name;
	}
	
	public int hashCode() {
		return Objects.hash(this.price,this.name);
	}
	
	public boolean equals(Object obj) {
		Car c=(Car)obj;
		
		return this.price==c.price && this.name.equals(c.name);
	}
}
