package array;

public class identitymatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [][]arr=new int[2][2];
		
		arr[0][0]=1;
		arr[0][1]=0;
		arr[1][0]=0;
		arr[1][1]=1;
		
		boolean zerocheck=true;
		boolean onecheck=true;
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
			if(i==j) {
				if(arr[i][j]!=1) {
					onecheck=false;
				}
				}
			else{
				if(arr[i][j]!=0) {
					zerocheck=false;					
				}
			}
			}
		}
			if(zerocheck && onecheck) {
				System.out.println("identity matrix");
			}else {
				System.out.println("not identity matrix");
			
		}
	
	}
	}

