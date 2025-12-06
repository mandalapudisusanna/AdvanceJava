package advancejava;

import java.util.*;

public class Navigableset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NavigableSet<String> ST=new TreeSet<String>();
		ST.add("Pen");
		ST.add("Pencil");
        ST.add("Book");
        ST.add("Bag");
        System.out.println(ST);
        ST.add("Scale");
		ST.add("Eraser");
        System.out.println(ST);
	}

}
