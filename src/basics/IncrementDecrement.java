package basics;

public class IncrementDecrement {
    static void main() {
        int x=10;
        //if written seperately, behave alike
        x++; //11
        //OR
        ++x; //11
        //but if written with anything else, behave diff as pre nd post
        int y=50;
        System.out.println(y++); //print y and then increment the value
        System.out.println(y);
        System.out.println(++y); //increment value and then print

        int a=10;
        int b=a++;
        System.out.println(a+" "+b);
    }
}
