package iterator_interface;

import java.util.List;
import java.util.ListIterator;

public class list_iterator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer>list=List.of(11,22,33,33,11,56);
		
		ListIterator<Integer>itr=list.listIterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		System.out.println("*********");
		
		while(itr.hasPrevious()) {
			System.out.println(itr.previous());
		}
	}

}
