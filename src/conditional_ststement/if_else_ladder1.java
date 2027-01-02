package conditional_ststement;

public class if_else_ladder1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int marks=67;
//		                        40-60
		if(marks>=40 && marks<=60) {
			System.out.println("grade c");
		}
//		                         61-80
		else if(marks>61 && marks<=80) {
			System.out.println("grade b");
		}
//		                         81-100
		else if(marks>81 && marks<=100) {
			System.out.println("grade a");
		}
	}
}
