import java.util.Locale;
import java.util.Scanner;

public class exc2_4 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

    int x,y, s;


        System.out.print(" Digite o valor de X:\n-->\t");
        x = sc.nextInt();

        System.out.print("Digite o valor de Y:\n-->\t");
        y = sc.nextInt();
      


        s = x+y; 

        System.out.printf("Soma = %d", s);

        sc.close();
    }
}