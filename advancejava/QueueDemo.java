package advancejava;
import java.util.*;
public class QueueDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<String>queue=new LinkedList<String>();
		queue.add("Pen");
		queue.add("Pencil");
        queue.add("Book");
        queue.add("Bag");
        System.out.println(queue);
        queue.add("Scale");
        queue.add("Eraser");
        System.out.println(queue);
        System.out.println(queue.size());
        queue.remove();
        System.out.println(queue);
        String X=queue.peek();
        System.out.println(X);
        System.out.println(queue.size());
        System.out.println(queue.poll());
	}
}
