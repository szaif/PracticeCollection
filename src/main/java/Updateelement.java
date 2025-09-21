import java.util.ArrayList;
import java.util.Arrays;

public class Updateelement {
    public static void main(String[]args)
    {
        ArrayList<String>elements = new ArrayList<String>(Arrays.asList("Red","Orange","White"));
        elements.remove(0);
        System.out.print(elements);
        elements.add(0,"Velvet");
        System.out.print(elements);

    }
}
