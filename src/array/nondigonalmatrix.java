package array;

public class nondigonalmatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [][]arr=new int [3][3];
		
		arr[0][0]=1;
		arr[0][1]=2;
		arr[0][2]=0;

		arr[1][0]=3;
		arr[1][1]=0;
		arr[1][2]=3;

		arr[2][0]=3;
		arr[2][1]=4;
		arr[2][2]=0;
		
		boolean zerocheck=true;
		boolean nonzerocheck=true;
		
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				if(i==j) {
					if(arr[i][j]==0) {
						zerocheck=false;
						
					}
				}
				else {
					if(arr[i][j]!=0) {
						nonzerocheck=false;
					}
				}
			}
		}
		if(zerocheck && nonzerocheck) {
			System.out.println("digonal matrix");
		}
		else {
			System.out.println("non digonal matrix");
		}
	}

}
