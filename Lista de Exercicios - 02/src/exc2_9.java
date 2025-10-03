import java.util.Locale;
import java.util.Scanner;

public class exc2_9 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

   Double a, b, c, aq, at, atr;
    
        

        

   System.out.print("Digite a medida A:\n-->\t");
        a = sc.nextDouble();

        System.out.print("Digite a medida B:\n-->\t");
        b = sc.nextDouble();

        System.out.print(" Digite a medida C:\n-->\t");
        c = sc.nextDouble();

        aq = a*a;
        at = a*b/2;
        atr=(a+b)*c/2;
      

       System.out.printf("AREA DO QUADRADO = %.4f\n", aq);
       System.out.printf(" AREA DO TRIANGULO = %.4f\n", at);
       System.out.printf("AREA DO TRAPEZIO = %.4f", atr);

     

        sc.close();
    }
}