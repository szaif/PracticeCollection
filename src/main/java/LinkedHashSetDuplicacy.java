import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;

public class LinkedHashSetDuplicacy {
    public static void main(String[]args)
    {
        ArrayList<Integer>numbers = new ArrayList<Integer>(Arrays.asList(1,2,3,2,2,4,5,4,6,7,5));
        //
        LinkedHashSet<Integer>linkedhashset = new LinkedHashSet<Integer>(numbers);
        ArrayList<Integer>uniquenumbers  = new ArrayList<Integer>(linkedhashset);
        System.out.println(uniquenumbers);




    }
}
