package basics;

public class typecasting {
    static void main() {
        char ch='a';
        int x = ch; //implicit typecasting
        System.out.println("ascii value of "+ch+" is: "+x);
        int y = 65;
        char ch2 = (char) y; //explicit typecasting
        System.out.println(ch2);
        int z='0'; //implicit cuz char to int
        System.out.println(z); //ascii value gets printed

        char c='b';
        System.out.println(c+0); // char+int becomes int i.e 98+0
        System.out.println(c+c); //98+98
    }
}
