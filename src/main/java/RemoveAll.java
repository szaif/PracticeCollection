import java.util.ArrayList;
import java.util.Arrays;

public class RemoveAll {
    public static void main(String[]args)
    {
        ArrayList<String>ar1 = new ArrayList<String>(Arrays.asList("a","d","f"));
        System.out.println("Check if array is empty "  +ar1.isEmpty());
        ar1.removeAll(ar1);
        System.out.println("After removal check if array is empty "+ar1.isEmpty());



    }
}
