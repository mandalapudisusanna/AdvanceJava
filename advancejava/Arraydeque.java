package advancejava;
import java.util.*;

public class Arraydeque {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayDeque<String>queue=new ArrayDeque<String>();
		queue.add("Pen");
		queue.add("Pencil");
        queue.add("Book");
        queue.add("Bag");
        System.out.println(queue);
        queue.add("Scale");
        queue.add("Eraser");
        System.out.println(queue);
	}

}
