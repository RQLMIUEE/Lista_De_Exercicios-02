import java.util.Locale;
import java.util.Scanner;

public class exc2_1{
    public static void main(String[] args) throws Exception {
       Locale.setDefault(Locale.US);
        Scanner sc  = new Scanner(System.in);

        Double larg, compr, vmetro, aeterre, prete;

        System.out.print("Digite a largura do terreno:\n-->\t");
        larg = sc.nextDouble();

        System.out.print("Digite o comprimento do terreno:\n-->\t");
        compr = sc.nextDouble();

        System.out.print("Digite o valor do metro quadrado:\n-->\t");
        vmetro = sc.nextDouble();

        aeterre = larg * compr;

        prete = aeterre * vmetro;


        System.out.printf(" Area do terreno = %.2f\n", aeterre);
        System.out.printf(" Preco do terreno = %.2f", prete);

        sc.close();

    }
    }


   
