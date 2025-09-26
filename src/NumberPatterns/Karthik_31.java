package NumberPatterns;

import java.util.Scanner;

public class Karthik_31 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int num = sc.nextInt();

        int num1 =1;

        for (int i=1; i<=num; i++)
        {
            for (int j=1; j<=i; j++)
            {
                System.out.print(num1+" ");
                num1++;
            }
            System.out.println();
        }
        sc.close();
    }
}
/*
1
2 3
4 5 6
7 8 9 10
 */
