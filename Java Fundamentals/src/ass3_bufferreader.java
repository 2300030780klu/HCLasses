import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ass3_bufferreader {
    public static void main(String[] args) throws IOException
    {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        double a = Double.parseDouble(br.readLine());
        double b = Double.parseDouble(br.readLine());
        double c = Double.parseDouble(br.readLine());
        double d = Double.parseDouble(br.readLine());
        double e = Double.parseDouble(br.readLine());

        double total = a + b + c + d + e;

        double per = (total / 500.0) * 100;

        System.out.println("Total Marks: " + total);
        System.out.printf("Percentage: %.2f%%", per);
    }

}
