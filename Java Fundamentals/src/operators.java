import java.util.Scanner;
import java.io.*;
public class operators {

        public static void main(String[] args) {
               Scanner sc=new Scanner(System.in);
            int a = sc.nextInt();
            int b=sc.nextInt();

            // Arithmetic operators
            System.out.println("Addition: " + (a + b));
            System.out.println("Subtraction: " + (a - b));
            System.out.println("Multiplication: " + (a * b));
            System.out.println("Division: " + (a / b));
            System.out.println("Modulus: " + (a % b));

            // Relational operators
            System.out.println("Equal: " + (a == b));
            System.out.println("Not Equal: " + (a != b));
            System.out.println("Greater: " + (a > b));
            System.out.println("Less: " + (a < b));

            // Logical operators
            System.out.println("AND: " + (a > 5 && b < 10));
            System.out.println("OR: " + (a > 5 || b > 10));
            System.out.println("NOT: " + !(a > b));

            // Assignment operators
            int c = 10;
            c += 5;
            System.out.println("Assignment: " + c);

            // Unary operators
            System.out.println("Increment: " + (++a));
            System.out.println("Decrement: " + (--b));

            // Bitwise operators
            System.out.println("Bitwise AND: " + (a & b));
            System.out.println("Bitwise OR: " + (a | b));
            System.out.println("Bitwise XOR: " + (a ^ b));

            // Shift operators
            System.out.println("Left Shift: " + (a << 1));
            System.out.println("Right Shift: " + (a >> 1));

            // Ternary operator
            int max = Math.max(a, b);
            System.out.println("Maximum: " + max);

            // instanceof operator
            String name = "Manoj";
            System.out.println(true);
        }
    }


