import java.util.LinkedList;

public class IterateLL {
    public static void main(String[]args)
    {
        LinkedList<String>lists= new LinkedList<String>();
        lists.add("a");
        lists.add("b");
        lists.add("c");
        lists.add("d");
        System.out.println(lists);
        for(String element:lists)
        {
            System.out.println(element);
        }




    }
}
