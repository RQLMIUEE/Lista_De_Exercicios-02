import java.util.Locale;
import java.util.Scanner;


public class exc2_2{
    public static void main(String[] args) throws Exception {
       Locale.setDefault(Locale.US);
        Scanner sc  = new Scanner(System.in);

        Double base, altu, area, peri, diag;

        System.out.print(" Base do retangulo:\n-->\t");
        base = sc.nextDouble();

        System.out.print(" Altura do retangulo:\n-->\t");
        altu = sc.nextDouble();

      
       area = altu*base;

        peri = (altu+base)*2;

        diag = Math.sqrt(altu*altu + base*base);
     

        System.out.printf("  AREA = %.4f\n", area);
        System.out.printf("  PERIMETRO = %.4f\n", peri);
        System.out.printf("  DIAGONAL = %.4f", diag);
        sc.close();

    }
    }


   
