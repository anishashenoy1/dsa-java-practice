package Loops;

import java.util.Scanner;

public class FactorialLoop {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int n = sc.nextInt();
        int fact = 1;
        for(int i=2;i<=n;i++) {
            fact *= i;
        }
        System.out.println(fact);
    }
}
