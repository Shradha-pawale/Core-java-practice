package collection_framework;

public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student s1=new Student(45,"shradha");
		Student s2=new Student(45,"shradha");
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
//		System.out.println(s1.equals(s2));
		
	}

}
class Student{
	int age;
	String name;
	
	public Student(int age,String name) {
		this.age=age;
		this.name=name;
	}
	
	public int hashCode() {
		return this.age+this.name.length();
	}
}
