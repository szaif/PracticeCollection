import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class SortArray {

    public static void main(String[]args)
    {
        ArrayList<String>colors = new ArrayList<String>(Arrays.asList("RED","ORANGE","PURPLE","SAFFRON","BLACK","BROWN"));
        Collections.sort(colors);
        System.out.print(colors);
        System.out.print(colors.subList(1,3));

    }
}
