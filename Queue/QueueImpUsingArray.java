
public class QueueImpUsingArray {
  public static class queueA{
    int[] arr=new int[100];
    int front=-1; int rear=-1;int size=0;
    void add(int val){
      if(front==-1){
        front=rear=0;
        arr[rear]=val;
        rear++;
        size++;
      }
      
      else if(rear==arr.length){
        System.out.println("Queue is full");
        return;
      }
      else{
        arr[rear]=val;
        rear++;
        size++;
      }
    }
    void remove(){
      if(front==-1){
        System.out.println("Queue is empty");
        return ;
      }else if(front==rear){
        rear=front=-1;
        size=0;
      }
      else{
        front++;
        size--;
      }
    }
    int size(){
      return size;
    }
    void display(){
      if(front==-1){
        System.out.println("Queue is empty!");
        return;
      }else{

      for(int i=front;i<rear;i++){
        System.out.print(arr[i]+" ");
      }
    }
      System.out.println();
    }
    int peek(){
      if(front==-1){
        System.out.println("queue is empty");
        return -1;
      }
      else{
        return arr[front];
      }
    }
    boolean isEmpty(){
      if(size()==0){
        return true;
      }else{
        return false;
      }
    }
  }
  public static void main(String[] args) {
    queueA q=new queueA();
    q.display();
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    q.display();
    q.remove();
    q.display();
    System.out.println(q.size());
  }

}
