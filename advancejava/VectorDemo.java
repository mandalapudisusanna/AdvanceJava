package advancejava;

import java.util.*;

public class VectorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<String> VT=new Vector<String>();
		VT.add("Pen");
		VT.add("Pencil");
        VT.add("Book");
        System.out.println("\t"+VT);
        VT.add("Bag");
        VT.add("Orange");
        VT.add("Banana");
        VT.add("Cherry");
        System.out.println("\t"+VT);
        VT.addFirst("STATIONARY");
        VT.addLast("FRUITS");
        System.out.println("\t"+VT);
        VT.removeFirst();
        VT.removeLast();
        System.out.println("\t"+VT);
	}

}
