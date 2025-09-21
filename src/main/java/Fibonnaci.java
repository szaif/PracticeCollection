public class Fibonnaci {
    public static void main (String[]args)
    {
        int firstnum= 0;
        int secondnum =1;
        int nextnum;
        int n = 10;

        for(int i = 1;i<=n;i++)
        {
            System.out.println(firstnum + ",");
            nextnum = firstnum+secondnum;
            firstnum = secondnum;
            secondnum = nextnum;
        }




    }
}
