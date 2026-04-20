import java.util.*;
public class Implementation {
    public static class Stack{
        Scanner sc=new Scanner(System.in);

        int[]arr=new int[10];
        int idx=0;
        void push(int x){
            if(idx==arr.length){
                System.out.println("stack is full");
                return;
            }
            arr[idx]=x;
            idx++;
        }
        int pop(){
            if(idx==0){
                System.out.println("stack is empty");
                return -1;
            }
            int top=arr[idx-1];
            arr[idx-1]=0;
            idx--;
            return top;
        }
        int peek(){
            if(idx==0){
                System.out.println("stack is empty");
                return -1;
            }
            return arr[idx-1];
        }
        int size(){
            return idx;
        }
        void display(){
            for(int i=0;i<=idx-1;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
        void displayRev(){
            for(int i=idx-1;i>=0;i--){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
        boolean isEmpty(){
            if(idx==0){
                return true;
            }else{
                return false;
            }
        }
        boolean isFull(){
            if(idx==arr.length){
                return true;
            }else{
                return false;
            }
        }
        void search(){
            int target=sc.nextInt();
            boolean found=false;
            for(int i=0;i<=idx-1;i++){
                if(arr[i]==target){
                    found=true;
                }
            }
            if(found){
                System.out.println("Yes element exist in stack");
            }else{
                System.out.println("No not in stack");
            }
            
        }
    }
    public static void main(String[] args) {
        
        Stack st=new Stack();
        st.push(1); 
        st.push(2);
        st.push(3);
        st.push(4);
        st.display();
        st.pop();
        st.display();
        st.displayRev();
        System.out.println(st.peek());
        System.out.println(st.size());
        st.search();
        
    }
}
