package Loops;
//print odd nos divisible by 3 frm 1 to 100
public class oddmultiplesof3 {
    static void main() {
        for(int i=3;i<=100;i=i+3) {
            if(i%2!=0) System.out.print(i+" ");
        }
    }
}
