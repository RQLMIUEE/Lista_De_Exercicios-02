import java.util.Locale;
import java.util.Scanner;

public class exc2_8 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

   Double vcm, cg;
    
        int d;

        System.out.print("Distancia percorrida:\n-->\t");
        d = sc.nextInt();

   System.out.print(" Combustível gasto:\n-->\t");
        cg = sc.nextDouble();



vcm = d/cg;
      

       System.out.printf(" Consumo medio = %.3f", vcm);

     

        sc.close();
    }
}