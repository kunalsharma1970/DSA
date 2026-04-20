import java.util.*;
public class nextGreater {
  public static void main(String[] args) {
    int[]arr={1,3,5,2,4,3,1};
    int[] res=new int[arr.length];
    int n=res.length;
    int m=arr.length-1;
    Stack<Integer>st=new Stack<>();
    res[n-1]=-1;
    st.push(arr[m-1]);
    for(int i=arr.length-2;i>=0;i--){
      while(st.peek()<=arr[i]){
        st.pop();
        if(st.size()==0) break;
      }
      if(st.size()==0){
        res[i]=-1;
      }else if(st.peek()>arr[i]){
        res[i]=st.peek();
      }
      st.push(arr[i]);
    }
    for(int i=0;i<res.length;i++){
      System.out.print(res[i]+" ");
    }
  }
}
