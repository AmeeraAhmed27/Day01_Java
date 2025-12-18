package day0;
import java.util.Scanner;

public class CondtionalStatement {
    public static void main(String[] args) {
        // Scanner → Input from external source
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your Age : ");
        int personAge = scanner.nextInt();

        String status = personAge >= 18 ? "good to vote" : "not good to vote";
        System.out.println(status);

        if (personAge > +18) {
            System.out.println("eligible for vote");
        } else {
            System.out.println("not eligible for vote");
        }

        // Program to check even or odd

        System.out.println("Enter a number to decide even or odd");
        int number = scanner.nextInt();
        if (number % 2 == 0) {
            System.out.println("The number " + number + " is even");
        } else {
            System.out.println("The number" + number + "is odd");
        }


        int number2 = scanner.nextInt();

        if(number2 >0){
            System.out.println("posative");
        } else if (number2 < 0) {
            System.out.println("Negative");

        }else{
            System.out.println("Zero");

        }

        scanner.close();
    }
}

