import java.util.*;
public class reverseQueue {
  public static void main(String[] args) {
    Queue<Integer> q=new LinkedList<>();
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    q.add(5);
    System.out.print(q);

    Stack<Integer>st=new Stack<>();
    while(q.size()>0){
      int x=q.remove();
      st.push(x);
    }
    System.out.println();
    while(st.size()>0){
      int x=st.pop();
      q.add(x);
    }
    System.out.println(q);
  }
}
