import java.util.*;
public class questions {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        // ques1-> toggle string upper to lower lower to upper.

        // StringBuilder sb=new StringBuilder(sc.nextLine());
        // for(int i=0;i<sb.length();i++){
        //     char ch=sb.charAt(i);
        //     if(ch==' '){
        //         continue;
        //     }
        //     int asci=(int)ch;
        //     boolean flag=true;
        //     if(asci>=48 && asci<=57){
        //         continue;
        //     }
        //     if(asci>=97){

        //         flag=false;
        //     }
        //     if(flag==true){
        //         asci+=32;
        //         char s=(char)asci;
        //         sb.setCharAt(i,s);
        //     }else{
        //         asci-=32;
        //         char s=(char)asci;
        //         sb.setCharAt(i,s);
        //     }
        // }
        // System.out.println(sb);

        // ques-2-> palindrome string ->
        // String s="abccbadfa";
        //  boolean flag=true;
        // int i=0; int j=s.length()-1;
        // while(i<j){
        //     if(s.charAt(i)!=s.charAt(j)){
        //         flag=false;
        //         break;
        //     }else{
        //         i++;
        //         j--;
        //     }
        // }
        // if(flag){
        //     System.out.println("yes");
        // }else{
        //     System.out.println("no");
        // }

        // String s="abccba";
        // StringBuilder sb=new StringBuilder(s);
        // sb.reverse();
        // String s1=sb+"";
        // if(s.equals(s1)){
        //     System.out.println("true");
        // }else{
        //     System.out.println("false");
        // }
    }
}
