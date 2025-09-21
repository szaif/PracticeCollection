import java.util.ArrayList;
import java.util.Arrays;

public class JoinArrays {
    public static void main (String[]args)
    {
        ArrayList<String> ar1 = new ArrayList<String>(Arrays.asList("a","b","c"));
        ArrayList<String> ar2 = new ArrayList<String>(Arrays.asList("d","e","f"));

        ArrayList<String> empty = new ArrayList<>();
        empty.addAll(ar1);
        empty.addAll(ar2);
        System.out.println(empty);





    }
}
