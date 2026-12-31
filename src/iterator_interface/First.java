package iterator_interface;

import java.util.Iterator;
import java.util.List;

public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer>list=List.of(11,22,33,44,22,4,1,33,24,44);
		Iterator<Integer>itr=list.iterator();
	
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

}
