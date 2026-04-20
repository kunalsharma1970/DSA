import java.util.*;
public class ReverseElementOfSameStack {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        Stack<Integer> gt=new Stack<>();
        Stack<Integer> rt=new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st);
        while(st.size()>0){
            gt.push(st.pop());
        }
        while(gt.size()>0){
            rt.push(gt.pop());
        }
        while(rt.size()>0){
            st.push(rt.pop());
        }
        System.out.println(st);

    }
}
