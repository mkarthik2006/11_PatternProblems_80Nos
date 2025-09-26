package NumberPatterns;

import java.util.Scanner;

public class Karthik_24 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num = sc.nextInt();

        for (int i =1; i<=num; i++)
        {
            for (int j=1; j<i; j++)
            {
                System.out.print(" ");
            }
            for (int j=num; j>=i; j--)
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
 7 6 5 4 3 2
  7 6 5 4 3
   7 6 5 4
    7 6 5
     7 6
      7
 */
