import java.util.*;
public class prefixToPost {
  public static void main(String[] args) {
    String pre="-9/*+5346";
    Stack<String>val=new Stack<>();
    for(int i=pre.length()-1;i>=0;i--){
      char ch=pre.charAt(i);
      int ascii=(int)ch;
      if(ascii>=48 && ascii<=57){
        String s=""+ch;
        val.push(s);
      }else{
        String v1=val.pop();
        String v2=val.pop();
        char o=ch;

        String t=v1+v2+ch;
        val.push(t);
      }
    }
    System.out.println(val.peek());
  }
}
