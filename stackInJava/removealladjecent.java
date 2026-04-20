import java.util.*;

public class removealladjecent {
  public static void main(String[] args) {
    int[]arr={1,1,1,2,2,2,3,4,5,10,10,10,6,6,6};
    int[]brr=new int[arr.length];
    Stack<Integer>st=new Stack<>();
    for(int i=0;i<arr.length;i++){
      if(st.size()==0){
        st.push(arr[i]);
      }else if(st.peek()!=arr[i]){
        st.push(arr[i]);
      }else if(st.peek()==arr[i]){
        if(i==arr.length-1 || arr[i]!=arr[i+1]){
          st.pop();
        }
      }
    }
    int[]res=new int[st.size()];
    for(int i=st.size()-1;i>=0;i--){
      res[i]=st.pop();
      System.out.print(res[i]+" ");
    }
    // System.out.print(res);
    
  }
}
