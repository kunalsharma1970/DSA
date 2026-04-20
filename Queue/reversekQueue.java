import java.util.*;
public class reversekQueue {
  public static void main(String[] args) {
    Queue<Integer> q=new LinkedList<>();
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    q.add(5);
    System.out.println(q);
    Stack<Integer> st=new Stack<>();
    int idx=2;
    while(q.size()>2){
      st.push(q.remove());
    }
    while(st.size()>0){
      q.add(st.pop());
    }
    Queue<Integer> q1=new LinkedList<>();
    for(int i=0;i<q.size()-idx;i++){
      q1.add(q.remove());
    }
    while(q1.size()>0){
      q.add(q1.remove());
    }
    System.out.println(q);
  }
}
