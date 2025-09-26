package StarPatterns;

import java.util.Scanner;

public class Karthik_59 {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int num = sc.nextInt();

        for (int i=num; i>=1; i--)
        {
           for (int j=1; j<=num-i; j++)
           {
               System.out.print(" ");
           }
           for (int j=1; j<=i; j++)
           {
               if (j==1 || j==i || i==num)
               {
                   System.out.print("* ");
               }else
               {
                   System.out.print("  ");
               }
           }
           System.out.println();
        }
        for (int i=2; i<=num; i++)
        {
            for (int j=1; j<=num-i; j++)
            {
                System.out.print(" ");
            }
            for (int j=1; j<=i; j++)
            {
                if (j==1 || j==i || i==num)
                {
                    System.out.print("* ");
                }else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
