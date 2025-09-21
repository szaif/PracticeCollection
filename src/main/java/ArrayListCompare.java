import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListCompare {

    public static void main(String[]args)
    {
        ArrayList<String> ar1 = new ArrayList<String>(Arrays.asList("anamika","beena","lily"));
        ArrayList<String>ar2 = new ArrayList<String>(Arrays.asList("anamika","beena","lily"));
        System.out.println(ar1.equals(ar2));


    }
}




