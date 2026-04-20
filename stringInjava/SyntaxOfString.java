import java.util.*;
public class SyntaxOfString{
    public static void main(String[] args) {
        String s="kunal sharma";
        String s1="kunal sharma";
        // System.out.println(s.length()); //12
        // System.out.println(s.charAt(3)); //a
        // System.out.println(s.indexOf("l")); //4
        // System.out.println(s.startsWith("kun")); //true
        // System.out.println(s.endsWith("rma"));  //true
        // System.out.println(s.contains("arm")); //true
        // System.out.println(s.toLowerCase()); //kunal sharma
        // System.out.println(s.toUpperCase()); //KUNAL SHARMA
        // System.out.println(s.compareTo(s1));  //0
        String s3=s.concat(" "+s1);
        System.out.println(s3);

    }
}
