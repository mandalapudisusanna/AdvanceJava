package advancejava;

import java.util.*;

public class StackDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<String> ST=new Stack<String>();
		ST.push("Pen");
		ST.push("Pencil");
        ST.push("Book");
        ST.push("Bag");
        System.out.println(ST);
        ST.pop();
		ST.pop();
        System.out.println(ST);
	}
}
