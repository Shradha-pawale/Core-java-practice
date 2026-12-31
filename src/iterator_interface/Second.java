
package iterator_interface;

import java.util.Iterator;
import java.util.List;

public class Second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer>list=List.of(10,20,30);
		
		Iterator<Integer>itr=list.iterator();
		
		System.out.println(itr.hasNext());
		System.out.println(itr.hasNext());
		System.out.println(itr.hasNext());
	}

}
