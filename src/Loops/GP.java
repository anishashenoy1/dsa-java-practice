package Loops;

import java.util.Scanner;
//display gp 1,2,4,8...upto n terms
public class GP {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of terms:");
        int n =sc.nextInt();
        int a=1,r=2;
        for(int i=1;i<=n;i++) {
            System.out.print(a+" ");
            a*=r;
        }
    }
}
