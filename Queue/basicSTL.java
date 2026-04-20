import java.util.*;
public class basicSTL {
  public static void main(String[] args) {
    Queue<Integer> q=new LinkedList<>();
    System.out.println(q.isEmpty());
    q.add(1);
    q.add(2);
    q.add(3);
    System.out.println(q.isEmpty());
    System.out.println(q);
    System.out.println(q.size());
    q.remove();
    System.out.println(q);
    System.out.println(q.size());
  }
}
