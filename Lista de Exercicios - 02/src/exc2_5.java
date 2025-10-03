import java.util.Locale;
import java.util.Scanner;

public class exc2_5 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

    Double preU, dinR, tr;
    int qtd;


        System.out.print(" Preço unitário do produto:\n-->\t");
        preU = sc.nextDouble();

        System.out.print("Quantidade comprada:\n-->\t");
        qtd = sc.nextInt();
      
        System.out.print("Dinheiro recebido:\n-->\t");
        dinR = sc.nextDouble();

        tr = dinR -  (preU*qtd) ;
        

        System.out.printf("Troco = %.2f",tr );

        sc.close();
    }
}