package array;

public class digonalmatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [][]arr=new int [2][2];
		arr[0][0]=2;
		arr[0][1]=0;
		arr[1][0]=0;
		arr[1][1]=3;
		
		boolean zerocheck=true;
		boolean nonzerocheck=true;
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
			if(i==j) {
				if(arr[i][j]==0) {
					zerocheck=false;
				}
			}else {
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
