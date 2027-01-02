package conditional_ststement;

public class if_else_ladder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int marks=45;
		if(marks>=90) {
			System.out.println("grade a");
		}
		else if(marks>=75) {
			System.err.println("grade b");
		}
		else if(marks>=60) {
			System.out.println("grade c");
		}
		else {
			System.out.println("fail");
		}
	}

}
