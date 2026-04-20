

public class StackImplementationUsingLinkedList {

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            
        }
    }
    public static class Stack{
        Node head=null;
        int size=0;
        void push(int x){
            Node temp=new Node(x);
            temp.next=head;
            head=temp;
            size++;
        }
        int pop(){
            if(head==null){
                System.out.println("Stack is empty!");
                return -1;
            }
            int x=head.data;
            head=head.next;
            size--;
            return x;
        }
        int peek(){
            if(head==null){
                System.out.println("Stack is empty!");
                return -1;
            }
            return head.data;
        }
        void displayRev(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
            System.out.println();
        }
        int size(){
            return size;
        }
        boolean isEmpty(){
            if(size==0){
                return true;
            }
            else{
                return false;
            }
        }
    }
    public static void main(String[] args) {
        Stack st=new Stack();
        st.push(5); //5
        st.push(6); //5 6
        st.push(7); //5 6 7 
        st.push(8); //5 6 7 8
        st.displayRev();  //8 7 6 5
        System.out.println(st.size());
        st.pop();   //5 6 7
        st.displayRev(); //7 6 5
        System.out.println(st.size()); //3
        System.out.println(st.isEmpty()); //false
        System.out.println(st.peek()); //7
    }
}
