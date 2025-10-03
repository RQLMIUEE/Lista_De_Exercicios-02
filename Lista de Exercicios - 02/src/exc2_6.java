import java.util.Locale;
import java.util.Scanner;

public class exc2_6 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

   Double di, are;

   System.out.print("Digite o valor do raio do circulo:\n-->\t");
        di = sc.nextDouble();

        are = 3.14159*(di*di);

       System.out.printf("AREA = %.3f", are);

     

        sc.close();
    }
}