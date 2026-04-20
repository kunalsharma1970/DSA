import java.util.*;

public class infixToPost {
  public static void main(String[] args) {
    String s="9-(5+3)*4/6";
    Stack<String> val=new Stack<>();
    Stack<Character> op=new Stack<>();
    for(int i=0;i<s.length();i++){
      char ch=s.charAt(i);
      int ascii=(int)ch;
      if(ascii>=48 && ascii<=57){
        String t=""+ch;
        val.push(t);
      }else if(op.size()==0 || ch=='(' || op.peek()=='('){
        op.push(ch);
      }else if(ch==')'){
        while(op.peek()!='('){
          String v2=val.pop();
          String v1=val.pop();
          char o=op.pop();
          String m=v1+v2+o;
          val.push(m);
          // op.pop();
        }
        op.pop();
      }else{
        if(ch=='+'|| ch=='-'){
          String v2=val.pop();
          String v1=val.pop();
          char o=op.pop();
          String m=v1+v2+o;
          val.push(m);
          // op.pop();
          op.push(ch);
        }
        if(ch=='*'||ch=='/'){
          if(op.peek()=='*'||op.peek()=='/'){
          String v2=val.pop();
          String v1=val.pop();
          char o=op.pop();
          String m=v1+v2+o;
          val.push(m);
          // op.pop();
          op.push(ch);
          }else{
            op.push(ch);
          }
        }
      }
    }
    while(val.size()>1){
      String v2=val.pop();
          String v1=val.pop();
          char o=op.pop();
          String m=v1+v2+o;
          val.push(m);
          // op.pop();
    }
    String prefix=val.pop();
    System.out.println(prefix);
  }
}
