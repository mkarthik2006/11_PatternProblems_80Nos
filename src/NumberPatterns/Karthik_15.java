package NumberPatterns;

import java.util.Scanner;

public class Karthik_15 {
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num = sc.nextInt();

        for (int i=num; i>=1; i--)
        {
            for (int j=2*num-i; j>i; j--)
            {
                System.out.print(" ");
            }
            for (int j=i; j>=1; j--)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
        sc.close();
    }

}

/*
7 6 5 4 3 2 1
  6 5 4 3 2 1
    5 4 3 2 1
      4 3 2 1
        3 2 1
          2 1
            1
 */
