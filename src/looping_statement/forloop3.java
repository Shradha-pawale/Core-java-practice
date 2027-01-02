package looping_statement;

public class forloop3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int sum=0;
		int counter=0;
		
		for(int i=1;i<=20;i++) {
			if(i%2==0 && i%3==0) {
				System.out.println(i);
				sum=sum+i;
				counter++;
			}
			}
    	System.out.println("sum:"+sum);
		System.out.println("counter:"+counter);
		}
	}


