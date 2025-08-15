import java.util.Scanner;
public class GradingSystem {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the average marks of the student: ");
        float avg=sc.nextFloat();
        if(avg>=90)
        {
            System.out.println("Excellent, you got A");
        }
        else if(avg>=75)
        {
            System.out.println("Very good, you got B");
        }
        else if(avg>=60)
        {
            System.out.println("Good, you got C");
        }
        else if(avg>=35)
        {
            System.out.println("Ok, you got D");
        }
        else{
            System.out.println("Sorry, you have failed");
        }



    }
}
