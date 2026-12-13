package PatternPrinting;

import java.util.Scanner;
// * or j or i or (char)j+64 etc
public class triangle {
    static void main() {
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1;i<=n;i++) {
            for(int j=1;j<=i;j++) {
                System.out.print((char)(i+64)+" ");
            }
            System.out.println();
        }

    }
}
