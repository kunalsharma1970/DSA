import java.util.*;
public class deleteThirdElement {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);
        Stack<Integer>gt=new Stack<>();
        int idx=3;
        while(st.size()>idx){
            gt.push(st.pop());
        }
        st.pop();
        while(gt.size()>0){
            st.push(gt.pop());
        }
        System.out.println(st);

   }
}
