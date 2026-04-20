import java.util.*;
public class print {
  public static void main(String[] args) {

    // 1->using only loop->
    Queue<Integer> q=new LinkedList<>();
    q.add(1);
    q.add(2);
    q.add(3);
    while(q.size()>0){
      System.out.print(q.peek()+" ");
      q.remove();
    }

    // 2->using extra queue->

    Queue<Integer> q1=new LinkedList<>();
    q1.add(1);
    q1.add(2);
    q1.add(3);
    Queue<Integer>q2=new LinkedList<>();
    while(q.size()>0){
      System.out.print(q.peek()+" ");
      q1.add(q.remove());
    }
    System.out.println();
    while(q1.size()>0){
      System.out.print(q1.peek()+" ");
      q1.remove();
    }
  }
}
