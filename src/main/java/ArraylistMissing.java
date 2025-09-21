import java.util.ArrayList;
import java.util.Arrays;

public class ArraylistMissing {
    public static void main (String[]args)
    {
        ArrayList<String>ar1 =new ArrayList<String>(Arrays.asList("A","B","C","D","F","M"));
        ArrayList<String>ar2 = new ArrayList<String>(Arrays.asList("A","B","C","D","E"));
       // ar1.removeAll(ar2);
        //System.out.println(ar1);
        ar1.retainAll(ar2);
        System.out.println(ar1);





    }
}
