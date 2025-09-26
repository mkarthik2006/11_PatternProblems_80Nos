package StarPatterns;

import java.util.Scanner;

public class Karthik_47 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int num = sc.nextInt();

        for (int i =num; i>=1; i--)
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
