import java.util.ArrayList;
import java.util.Arrays;

public class Searchelement {
    public static void main (String[]args)
    {
        ArrayList<String>elements = new ArrayList<String>(Arrays.asList("Red","White","Black"));
        if(elements.contains("Yellow"))
        {
            System.out.print("Found element");}
        else{
            System.out.print("Element not found");
        }
    }

}
