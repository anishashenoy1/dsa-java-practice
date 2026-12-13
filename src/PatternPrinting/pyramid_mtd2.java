package PatternPrinting;

import java.util.Scanner;
// nsp - no. of spaces & nst - no. of stars
public class pyramid_mtd2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int nsp=n-1, nst=1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= nsp; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <=nst; j++) {
                System.out.print("*"+" ");
            }
            nsp-=1;
            nst+=2;
            System.out.println();
        }
    }
}
