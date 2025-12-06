package advancejava;

import java.util.*;

public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String> LT=new LinkedList<String>();
		LT.add("Pen");
		LT.add("Pencil");
        LT.add("Book");
        System.out.println("\t"+LT);
        LT.add("Bag");
        LT.add("Orange");
        LT.add("Banana");
        LT.add("Cherry");
        System.out.println("\t"+LT);
        LT.addFirst("STATIONARY");
        LT.addLast("FRUITS");
        System.out.println("\t"+LT);
        LT.removeFirst();
        LT.removeLast();
        System.out.println("\t"+LT);
	}

}
