package NumberPatterns;

import java.util.Scanner;

public class Karthik_27 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int num = sc.nextInt();

        for (int i=1; i<=num; i++)
        {
            int num1;
            if(i%2 == 0)
            {
                num1=0;
                for (int j=1; j<=num; j++)
                {
                    System.out.print(num1);
                    num1 = (num1 ==0)?1:0;
                }
            }
            else{
                num1=1;
                for (int j=1; j<=num; j++)
                {
                    System.out.print(num1);
                    num1 = (num1 == 0)? 1:0;
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
/*
1010101
0101010
1010101
0101010
1010101
0101010
1010101
 */