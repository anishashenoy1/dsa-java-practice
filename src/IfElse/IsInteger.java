package IfElse;

import java.util.Scanner;
// take a real no. input frm user nd check if it is integer or not
public class IsInteger {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a real no: ");
        double n = sc.nextDouble();
        int x = (int) n;
        if(n-x == 0) {  // or if(n == (int) n) {
            System.out.println("is an integer");
        }
        else {
            System.out.println("not an integer");
        }
    }
}
