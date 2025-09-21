import java.util.HashMap;

public class HashMapCompare {
    public static void main(String[]args)
    {
        HashMap<Integer,String> hp1 = new HashMap<Integer,String>();
        hp1.put(1,"A");
        hp1.put(2,"B");
        hp1.put(3,"C");

        HashMap<Integer,String>hp2 = new HashMap<Integer,String>();
        hp2.put(3,"C");
        hp2.put(1,"A");
        hp2.put(2,"B");

        HashMap<Integer,String>hp3 = new HashMap<Integer,String>();
        hp3.put(1,"A");
        hp3.put(2,"B");
        hp3.put(3,"C");
        hp3.put(3,"D");


        //System.out.println(hp1.keySet().equals(hp2.keySet()));

        //find the extra keys
        System.out.println(hp2.keySet().retainAll(hp3.keySet()));





    }
}
