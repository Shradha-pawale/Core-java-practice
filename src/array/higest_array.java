package array;

public class higest_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//	finding highest array
	int []arr= {34,85,943,345};
	int num=-2147483648;
	for(int i=0;i<arr.length;i++) {
		if(arr[i]>num) {
			num=arr[i];
		}
	}
	System.out.println(num);
	}

}
