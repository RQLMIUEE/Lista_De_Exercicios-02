import java.util.Locale;
import java.util.Scanner;

public class exc2_7 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

   Double vh, tt;
        String n;
        int t;

        System.out.print("Nome:");
        n = sc.nextLine();


   System.out.print("Valor por hora:\n-->\t");
        vh = sc.nextDouble();


System.out.print("Horas trabalhadas:\n-->\t");
t = sc.nextInt();

tt= vh*t;

      

       System.out.printf(" O pagamento para %s deve ser %.2f", n, tt);

     

        sc.close();
    }
}