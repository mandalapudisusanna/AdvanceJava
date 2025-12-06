package advancejava;

import java.util.*;

public class Identityhashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IdentityHashMap<Integer,String>ihm=new IdentityHashMap<Integer,String>();
		ihm.put(1,"Susanna");
		ihm.put(2,"Dolly");
		ihm.put(3,"Buddu");
		ihm.put(4,"Lilly");
		System.out.println(ihm);
	}

}
