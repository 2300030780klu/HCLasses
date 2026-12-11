import java.util.Scanner;
public class ass3_scanner {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter marks in 5 subjects:");

            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();
            double d = sc.nextDouble();
            double e = sc.nextDouble();

            double total = a + b + c + d + e;

            double per = (total / 500.0) * 100;

            System.out.println("Total Marks: " + total);
            System.out.printf("Percentage:%.2f%%",per);
        }
    }

