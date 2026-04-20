import java.util.*;
public class CopyStack {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st);

        Stack<Integer>gt=new Stack<>();
        while(st.size()>0){
            gt.push(st.pop());
        }
        Stack<Integer>kt=new Stack<>();
        while(gt.size()>0){
            kt.push(gt.pop());
        }
        System.out.println(kt);


    }
}
