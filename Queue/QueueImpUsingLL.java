public class QueueImpUsingLL {
  public static class Node{
    int data;
    Node next;

    Node(int data){
    this.data=data;
   }
  }
  
  public static class LL{
    Node head=null;
    Node tail=null;
    int size=0;
    void add(int data){
      Node a=new Node(data);
      if(head==null){
        head=tail=a;
        size++;
      }else {
        tail.next=a;
        tail=tail.next;
        size++;
      }
    }
    void remove(){
      if(head==null){
        System.out.println("Queue is empty");
        return;
      }else{
        head=head.next;
        size--;
      }
    }
    int peek(){
      if(head==null){
        System.out.println("Queue is empty!");
        return 1;
      }else{
        return head.data;
      }
    }
    void display(){
      if(head==null){
        System.out.println("Queue is empty!");
        return;
      }else{
        Node temp=head;
        while(temp!=null){
          System.out.print(temp.data+" ");
          temp=temp.next;
        }
        System.out.println();
      }
    }
     
  }
  public static void main(String[] args) {
    LL q=new LL();
    q.display();
    q.add(1);
    q.add(2);
    q.add(3);
    q.display();
    q.remove();
    q.display();
    System.out.println(q.peek());
    System.out.println(q.size);
  }
}
