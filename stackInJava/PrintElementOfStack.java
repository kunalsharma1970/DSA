import java.util.*;
public class PrintElementOfStack {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

        // 1-> 1st methhod->
        // Stack<Integer>gt=new Stack<>();
        // Stack<Integer>kt=new Stack<>();
        // while(st.size()>0){
        //     gt.push(st.pop());
        // }
        // while(gt.size()>0){
        //     System.out.println(gt.peek());
        //     kt.push(gt.pop());
        // }
        

        // 2-> 2nd method.

        // int n= st.size();
        // int []arr=new int[n];
        // for(int i=n-1;i>=0;i--){
        //     arr[i]=st.pop();
        // }
        // for(int i=0;i<n;i++){
        //     System.out.println(arr[i]+" ");
        //     st.push(arr[i]);
        // }
        
    } 
}
