package NumberPatterns;

import java.util.Scanner;

public class Karthik_29 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int num = sc.nextInt();
         for (int i=0; i<num; i++)
         {
             for (int j=0; j<num; j++)
             {
                 if(i == j)
                 {
                     System.out.print(i);
                 }else {
                     System.out.print(0);
                 }
             }
             System.out.println();
         }
         sc.close();
    }
}
/*
0000000
0100000
0020000
0003000
0000400
0000050
0000006
 */
