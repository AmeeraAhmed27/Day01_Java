package day0;

public class Operators {
    public static void main(String[] args) {
    //int a = 10;
    //int b = 20;
        int a = 20;
        int b = 20;
        System.out. println(a==b);
        System.out.println(a!=b);
        a = a + 2;
        System.out. println(a);
    //shorthand assignment
        a += 2; // a = a + 2 = 22
        a -= 2;
        a *= 2;
        System.out. println(a==b);
        System.out.println(a!=b);

    System.out. println(a + b); // 30
    System.out. println("The sun of int a and int b is: " + a + b);
    System.out. println("The sum of int a and int b is:" + (a + b));

    System.out. printf ("The sum of a and b is: %d%n", a+b);
    System.out.printf("The murti of a and b is: %d%n", a*b);
    System.out.printf ("The div of a and b is: %d%n", b/a);
    System.out.printf("The sub of a and b is: %d%n", b-a);



        int x = 1564165456;
        int y = 566;
        System.out.println(x % y);

        // Relational Operators
        System.out.println(a > b); // false
        System.out.println(a < b); // true
        System.out.println(a >= b); // false
        System.out.println(a <= b); // true
        System.out.println(a == b); // false
        System.out.println(a != b); // true

        // Logical Operators
        double abdi=65;
        double almi = 70;
        boolean val1 = true;
        boolean val2 = false;
        System.out.println(val1 && val2);
        System.out.println(val1||val2);
        if (abdi> almi && val1) {
           System.out.println("abdi");
        }
        else {
        System.out.println("almi");
        }


        //Increment and Decrement Operators
        int num = 10;
        System.out.println(num++);
        System.out.println(num);
        // System.out.println(num);

        System.out.println(++num);// pre-increment

        int a1 = 100;
        int b1 = 200;
        int c;
        c = (a1>b1)?a1:b1;  //ternary operator
        System.out .print("The largest value is: " + c);
        if(a1>b1){

        c = a1;
        }
        else {
            c=b1;
        }
    System.out.println("The largest value is: "+ c);
    }
}