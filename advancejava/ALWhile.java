package advancejava;

import java.util.ArrayList;
import java.util.Iterator;

public class ALWhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String>AT=new ArrayList<String>();
		AT.add("Pen");
		AT.add("Pencil");
        AT.add("Book");
        System.out.println(AT);
        AT.add("Bag");
        AT.add("");
        System.out.println(AT);
        AT.add("Orange");
        AT.add("");
        AT.add(3,"Apple");
        AT.add("Banana");
        AT.add("Cherry");
        AT.add("");
        System.out.println(AT);
        Iterator<String> itr=AT.iterator();
        while(itr.hasNext()) {
        	String x=(String) itr.next();
        	System.out.println("\t"+x);
        }
	}

}
