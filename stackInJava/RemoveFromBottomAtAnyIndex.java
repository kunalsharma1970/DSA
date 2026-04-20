import java.util.*;
public class RemoveFromBottomAtAnyIndex {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);

        Stack<Integer>gt=new Stack<>();
        int indx=3;
        while(st.size()>indx+1){
            gt.push(st.pop());
        }
        st.pop();
        while(gt.size()>0){
            st.push(gt.pop());
        }
        System.out.println(st);
    }
}
