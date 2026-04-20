import java.util.*;
public class Builder {
    public static void main(String[] args) {
        // StringBuilder str=new StringBuilder("hello");
        // str.append("world");
        // System.out.println(str);
        // str.setCharAt(0, 'm');
        // System.out.println(str);
        // str.insert(0,'h');
        // System.out.println(str);
        // str.deleteCharAt(0);
        // System.out.println(str);

        StringBuilder sb=new StringBuilder("physics");
        sb.reverse();  //scisyhp
        System.out.println(sb);  
        sb.reverse(); //physics
        sb.delete(3,6); // phys
        System.out.println(sb);
        System.out.println(sb.indexOf("s"));
        
    }
}
