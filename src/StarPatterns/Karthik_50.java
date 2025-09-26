package StarPatterns;

import java.util.Scanner;

public class Karthik_50 {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int num = sc.nextInt();

        for (int i =1; i<=num; i++)
        {
            for (int j =2*num-i; j>i; j--)
            {
                System.out.print(" ");
            }
            for (int j=1; j<=i; j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i=num-1; i>=1; i--)
        {
            for (int j=2*num-i; j>i; j--)
            {
                System.out.print(" ");
            }
            for (int j=i; j>=1; j--)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}
