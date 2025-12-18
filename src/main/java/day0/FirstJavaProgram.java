package day0;

import java.util.Scanner;

public class FirstJavaProgram {
    public static void main (String[] args) {
// Ex: Print Hello Big Boy! → comment
        System.out. println("Hello big boy!");

        // Variable
// Declaration
//DataType variableName = value; //Initializat
        String firstName = "Ehab"; //String can contai
        String x = "5";
        String y = "10";
        System.out. println(x + y);

        //Numbers
        int x2 = 5;
        int y2 = 10;
        System.out. print("the sum of 5 and 10 is: ");
        System. out. println(x2 + y2    );

        //float
        float f = 3.5F;
        System.out.println(f);

        //Double double
        double d = 1.423;
        d = 5;
        System.out.println(d);

        String first = "Ameera" ;
        String Last = "Ahmed";

        String fullName = first + Last;
        int age = 25;
        String dateOfBirth = "20/12/1999";
        String job = "Software Engineer";
        double income = 10.5;

        System.out.printf("Hello my full name is: %s%n"
                + "my age is: %s%n"
                + "my date of birth is: %s%n"
                + "my job is: %s%n"
                + "my income is: %.2f EGP%n", fullName, age, dateOfBirth, job, income);

        Scanner scanner= new Scanner(System.in);

        int number = scanner.nextInt();

        if(number >0){
            System.out.println("posative");
        } else if (number < 0) {
            System.out.println("Negative");

        }else{
            System.out.println("Zero");

        }

    }}
