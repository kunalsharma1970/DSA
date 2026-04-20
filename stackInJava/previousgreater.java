import java.util.*;
public class previousgreater{
  public static void main(String[] args) {
    int[]arr={1,3,5,2,1,4,3,2};
    int []res=new int[arr.length];
    Stack<Integer>st=new Stack<>();
    res[0]=-1;
    st.push(arr[0]);
    for(int i=1;i<arr.length;i++){
      while(st.peek()<=arr[i]){
        st.pop();
        if(st.size()==0){
        break;
      }
      }
      if(st.size()==0){
        res[i]=-1;
      }
       else if(st.peek()>arr[i]){
        res[i]=st.peek();
      }
      st.push(arr[i]); 
    }
    for(int i=0;i<res.length;i++){
      System.out.print(res[i]+" ");
    }
    
  }
}