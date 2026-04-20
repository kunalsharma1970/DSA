import java.util.*;

public class simpleQueue{
  int[] arr = new int[4];
  int front = -1, rear = -1;

  void enqueue(int val){
    if(rear == arr.length){
      System.out.println("Queue is full");
      return;
    }
    if(front == -1){
      front = rear = 0;
    }
    arr[rear] = val;
    rear++;
  }

  void deQueue(){
    if(front == -1){
      System.out.println("Queue is empty");
      return;
    }
    if(front == rear-1){
      front = rear = -1;
    } else {
      front++;
    }
  }

  int frontPeek(){
    if(front == -1){
      System.out.println("Queue is empty");
      return -1;
    }
    return arr[front];
  }

  int rearPeek(){
    if(rear == -1){
      System.out.println("Queue is empty");
      return -1;
    }
    return arr[rear-1];
  }

  void display(){
    if(front == -1){
      System.out.println("Queue is empty");
      return;
    }
    for(int i = front; i < rear; i++){
      System.out.print(arr[i] + " ");
    }
    System.out.println();
  }

  public static void main(String[] args) {
    simpleQueue q = new simpleQueue();
    q.display();
    q.enqueue(10);
    q.enqueue(20);
    q.enqueue(30);
    q.enqueue(10);
    q.enqueue(30);
    q.display();

    q.deQueue();
    q.display();
  }
}