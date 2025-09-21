import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Compare {

    public  static void main(String[]args)
    {
        ArrayList<String>ar1 = new ArrayList<String>(Arrays.asList("A","B","C","D"));
        ArrayList<String>ar2 = new ArrayList<String>(Arrays.asList("B","M","N","D"));
        System.out.println(ar1.equals(ar2));
        Collections.sort(ar2);
        System.out.println(ar1.equals(ar2));
       Collections.swap(ar1,0,2);
       System.out.println(ar1);




    }
}
