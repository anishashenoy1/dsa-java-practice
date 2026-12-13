package Loops;
import java.util.Scanner;

public class AP {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of terms:");
        int n = sc.nextInt();
        for(int i=2;i<=3*n-1;i+=3) {
            System.out.print(i+" ");
        }
//        or
//        int a=2,d=3;
//        for(int i=1;i<=n;i++) {
//        System.out.print(a+" ");
//        a+=d;
    }
}
