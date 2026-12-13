package IfElse;

import java.util.Scanner;

public class point {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a point(x,y) : ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        if (x==0 && y==0) System.out.println("origin");
        else if (x==0) System.out.println("point lies on y-axis");
        else if (y==0) System.out.println("point lies on x-axis");
        else if (x>0 && y>0) System.out.println("first quadrant");
        else if(x<0 && y>0) System.out.println("second quadrant");
        else if(x<0 && y<0) System.out.println("third quadrant");
        else if(x>0 && y<0) System.out.println("fourth quadrant");
    }
}
