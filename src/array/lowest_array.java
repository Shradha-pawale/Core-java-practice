package array;

public class lowest_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [] arr= {566767,8756,46,8967};
		int num=2147483647;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<num) {
				num=arr[i];
			}
		}
		System.out.println(num);
}
}