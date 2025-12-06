package advancejava;
import java.util.*;
public class DequeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Deque<String>queue=new ArrayDeque<String>();
		queue.add("Pen");
		queue.add("Pencil");
        queue.add("Book");
        queue.add("Bag");
        System.out.println(queue);
        queue.add("Scale");
        queue.add("Eraser");
        System.out.println(queue);
        queue.remove();
        System.out.println(queue);
	}
}
