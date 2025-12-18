package day0;

public class DataType {

    public static void main(String[] args)

    {
        // Primitive Data Types
        int myInt = 100; // Size 4 bytes
        byte myByte = 10; //Size 1 byte
        short myShort = 30000; // Size 2 bytes
        long myLong = 100000L; // size 8 bytes
        System.out.println( "Integer: " + myInt);
        System.out.println(  "Byte: " + myByte);
        System.out.println( "Short: " +myShort);
        System.out.println("Long: " + myLong);
        float myFloat = 5.75456465456456F; //Size 4 bytes
        double myDouble=  19.998888888888888888888888888; // Size 8 bytes
        System.out.println("Float: " + myFloat);
        System.out.println("Double: " + myDouble);
        char myChar = 'A'; // Size 2 bytes
        System.out.println("Character: " +myChar);
        boolean myBoolean = true; // Size 1 bit, default false
        System.out.println("Boolean: " + myBoolean);
    }
}