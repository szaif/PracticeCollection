public class Palindrome {
    public static void main(String[]args)
    {
        int number = 2345;
        int reverse = 0;

        while(number!=0)
        {
            int digits = number%10;
            reverse = reverse* 10+ digits;
            number = number/10;
        }
           if(number==reverse)
               System.out.println("Palindrome number");
           else
               System.out.println("Not a Palindrome number");
    }


}
