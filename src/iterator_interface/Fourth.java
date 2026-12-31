package iterator_interface;

import java.util.ArrayDeque;
import java.util.Iterator;

public class Fourth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayDeque<Integer>arr=new ArrayDeque<Integer>();
		
		arr.add(13);
		arr.add(16);
		arr.add(23);
		arr.add(16);
		arr.add(19);
		arr.add(3);

		Iterator<Integer>itr=arr.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
	}

}
