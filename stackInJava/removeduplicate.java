import java.util.*;
public class removeduplicate{
  public static void main(String[] args) {
    int[]arr={1,1,1,2,2,3};
    Stack<Integer>st=new Stack<>(); int count=0;
        for(int i=0;i<arr.length;i++){
          if(st.size()==0 || st.peek()!=arr[i]){
            st.push(arr[i]);
          }
        }
        System.out.println(st);
        while(st.size()>0){
          count++;
          st.pop();
        }
        System.out.println(count);
  }
}