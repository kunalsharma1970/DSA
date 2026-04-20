import java.util.*;
public class SubString {
   public static void main(String[] args) {
        // String str="abcdef";
        // System.out.println(str.substring(0,3));
        // System.out.println(str.substring(0,6));
        // System.out.println(str.substring(0));
        // System.out.println(str.substring(2,3));

        // String s="physics";
        // for(int i=2;i<4;i++){
        //     System.out.println(s.substring(i));
        // }

        // String s="abcd";
        // for(int i=0;i<=3;i++){
        //     for(int j=i+1;j<=4;j++){
        //         System.out.print(s.substring(i,j)+" ");
        //     }
        // }
        // String s="hello";  //heylo bana h isse
        // System.out.println(s.substring(0,2)+"y"+s.substring(3));

        String s1="hello";
        String s2="hello";
        String s3= new String("hello");
        System.out.println(s1==s2); //true
        System.out.println(s1==s3); //false
        System.out.println(s1.equals(s2)); //true
        System.out.println(s1.equals(s3)); //true
   } 
}
