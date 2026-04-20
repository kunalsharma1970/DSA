import java.util.ArrayList;
public class Arraylist{
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<Integer>();
        //add elements in list.

        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println(list);


        // get elements.
        int element=list.get(1);
        System.out.println(element);

        //add elemnet in between.

        list.add(1,5);
        System.out.println(list);

        //set element.

        list.set(0,5);
        System.out.println(list);

        //delete element.

        

    }
}