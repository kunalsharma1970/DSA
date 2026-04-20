import java.util.*;
public class InsertAtAnyIndex {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st);
        Stack<Integer>gt=new Stack<>();
        int idx=2;
        int x=8;
        while(st.size()>idx){
            gt.push(st.pop());
        }
        st.push(x);
        while(gt.size()>0){
            st.push(gt.pop());
        }
        System.out.println(st);

    }
}
