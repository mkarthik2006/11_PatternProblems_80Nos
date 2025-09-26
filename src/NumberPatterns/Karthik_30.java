package NumberPatterns;

import java.util.Scanner;

public class Karthik_30 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int num = sc.nextInt();

        for (int i=1; i<= num; i++)
        {
            int num1 = i;
            for (int j=1; j<=i; j++)
            {
                System.out.print(num1+" ");
                num1= num1+num-j;
            }
            System.out.println();
        }
        sc.close();
    }
}
/*
1
2 6
3 7 10
4 8 11 13
5 9 12 14 15

 */
