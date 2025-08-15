import java.util.Scanner;
public class ReverseaNumUsingaLoop
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number you want to reverse: ");
        int num=sc.nextInt();
        int revnum=0;
        while(num!=0)
        {
            int rem=num%10;
           revnum=revnum*10+rem;
            num=num/10;
        }
        System.out.println(revnum);
    }
}

