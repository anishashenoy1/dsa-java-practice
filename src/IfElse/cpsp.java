package IfElse;

import java.util.Scanner;

public class cpsp {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter cost price: ");
        int cp = sc.nextInt();
        System.out.print("Enter selling price: ");
        int sp = sc.nextInt();
        if (sp > cp) System.out.println("profit is: "+(sp-cp));
        else if (cp > sp) System.out.println("loss is: "+(cp-sp));
        else System.out.println("No profit no loss.");
    }
}
// profit % is (sp-cp)/cp * 100
//loss % is (cp-sp)/cp * 100