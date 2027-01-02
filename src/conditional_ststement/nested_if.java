package conditional_ststement;

public class nested_if {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		double salary=50000;
		
		if(salary>=25000) {
			if(salary<60000 && salary<30000) {
				System.out.println("medium salary");
			}
			else {
				System.out.println("high salary");
			}
		}
			else {
				System.out.println("less salary");
				
			}
		}

	}


