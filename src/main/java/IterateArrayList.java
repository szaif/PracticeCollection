import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IterateArrayList {

    public static void main (String[]args)
    {
     List<String> elements = new ArrayList<String>();
        elements.add("Red");
        elements.add("Orange");
        elements.add("Purple");

        for(String ele : elements)
        {
            System.out.print(ele);
        }
    }
}
