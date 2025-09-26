package NumberPatterns;

import java.util.Scanner;

public class Karthik_16 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num = sc.nextInt();

        for (int i=1; i<=num; i++)
        {
            for (int j=1; j<i; j++){
                System.out.print(" ");
            }
            for (int j=i; j<=num; j++){
                System.out.print(j);
            }
            System.out.println();
        }
        for (int i=num-1; i>=1; i--)
        {
            for (int j=1; j<i; j++){
                System.out.print(" ");
            }
            for (int j=i; j<=num; j++){
                System.out.print(j);
            }
            System.out.println();
        }
        sc.close();
    }
}

/*
1234567
 234567
  34567
   4567
    567
     67
      7
     67
    567
   4567
  34567
 234567
1234567
 */
